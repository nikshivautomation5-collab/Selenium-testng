package com.demo.listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import com.demo.config.ConfigReader;

/** Re-runs a failed test, up to retry.count times (see config.properties). */
public class RetryAnalyzer implements IRetryAnalyzer {

    private static final int MAX_RETRY = ConfigReader.getInt("retry.count");
    private int count = 0;

    @Override
    public boolean retry(ITestResult result) {
        if (count < MAX_RETRY) {
            count++;
            return true;
        }
        return false;
    }
}