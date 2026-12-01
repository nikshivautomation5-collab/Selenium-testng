package com.demo.utils;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public final class TestDataUtil {

    private static final Logger log =
            LogManager.getLogger(TestDataUtil.class);

    private TestDataUtil() {
        // Prevent object creation
    }

    // ==========================================
    // READ CSV FILE - GENERIC
    // ==========================================

    public static Object[][] readCSV(String filePath)
            throws Exception {

        log.info("Reading CSV file: {}", filePath);

        List<Object[]> data = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filePath))) {

            String headerLine = reader.readLine();

            if (headerLine == null) {
                throw new IllegalArgumentException(
                        "CSV file is empty: " + filePath
                );
            }

            String[] headers = headerLine.split(",", -1);

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] values = line.split(",", -1);

                if (values.length != headers.length) {
                    throw new IllegalArgumentException(
                            "Column count mismatch in CSV row: " + line
                    );
                }

                Object[] rowData = new Object[headers.length];

                for (int i = 0; i < headers.length; i++) {
                    rowData[i] = values[i].trim();
                }

                data.add(rowData);
            }
        }

        log.info("CSV records loaded: {}", data.size());

        return data.toArray(new Object[0][]);
    }

    // ==========================================
    // READ EXCEL FILE - GENERIC
    // ==========================================

    public static Object[][] readExcel(
            String filePath,
            String sheetName) throws Exception {

        log.info("Reading Excel file: {}", filePath);

        List<Object[]> data = new ArrayList<>();

        DataFormatter formatter = new DataFormatter();

        try (FileInputStream input =
                     new FileInputStream(filePath);

             Workbook workbook =
                     WorkbookFactory.create(input)) {

            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new IllegalArgumentException(
                        "Sheet not found: " + sheetName
                );
            }

            Row headerRow = sheet.getRow(0);

            if (headerRow == null) {
                throw new IllegalArgumentException(
                        "Excel header row is missing"
                );
            }

            int columnCount = headerRow.getLastCellNum();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                if (row == null) {
                    continue;
                }

                Object[] rowData = new Object[columnCount];

                boolean emptyRow = true;

                for (int j = 0; j < columnCount; j++) {

                    String value = formatter.formatCellValue(
                            row.getCell(
                                    j,
                                    Row.MissingCellPolicy.RETURN_BLANK_AS_NULL
                            )
                    ).trim();

                    rowData[j] = value;

                    if (!value.isEmpty()) {
                        emptyRow = false;
                    }
                }

                if (!emptyRow) {
                    data.add(rowData);
                }
            }
        }

        log.info("Excel records loaded: {}", data.size());

        return data.toArray(new Object[0][]);
    }

    // ==========================================
    // READ CSV HEADERS
    // ==========================================

    public static String[] getCSVHeaders(String filePath)
            throws Exception {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filePath))) {

            String headerLine = reader.readLine();

            if (headerLine == null) {
                throw new IllegalArgumentException(
                        "CSV file is empty"
                );
            }

            return headerLine.split(",", -1);
        }
    }

    // ==========================================
    // READ EXCEL HEADERS
    // ==========================================

    public static String[] getExcelHeaders(
            String filePath,
            String sheetName) throws Exception {

        DataFormatter formatter = new DataFormatter();

        try (FileInputStream input =
                     new FileInputStream(filePath);

             Workbook workbook =
                     WorkbookFactory.create(input)) {

            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null || sheet.getRow(0) == null) {
                throw new IllegalArgumentException(
                        "Sheet or header row not found"
                );
            }

            Row headerRow = sheet.getRow(0);

            int columnCount = headerRow.getLastCellNum();

            String[] headers = new String[columnCount];

            for (int i = 0; i < columnCount; i++) {

                headers[i] = formatter.formatCellValue(
                        headerRow.getCell(i)
                ).trim();
            }

            return headers;
        }
    }

    // ==========================================
    // CONVERT DATA INTO HEADER-VALUE MAP
    // ==========================================

    public static Map<String, String> getRowAsMap(
            String[] headers,
            Object[] rowData) {

        Map<String, String> rowMap = new LinkedHashMap<>();

        for (int i = 0; i < headers.length; i++) {

            rowMap.put(
                    headers[i].trim(),
                    String.valueOf(rowData[i])
            );
        }

        return rowMap;
    }
}