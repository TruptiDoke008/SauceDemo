package Allteste.utils;

import org.testng.ITestContext;
import org.testng.ITestListener;

import com.aventstack.extentreports.ExtentReports;

public class ExtentListener implements ITestListener {

    ExtentReports extent = ExtentManager.getExtentReport();

    @Override
    public void onFinish(ITestContext context) {
        extent.flush(); // ✅ now safe
    }
}
