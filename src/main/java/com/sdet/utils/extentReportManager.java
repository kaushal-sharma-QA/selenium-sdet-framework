package com.sdet.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


public class extentReportManager {
    private static ExtentReports extent;

    public static ExtentReports getInstance()
    {
        if(extent == null)
        {
            extent = createInstance();
        }
        return extent;
    }
    private static ExtentReports createInstance()
    {
        String reportpath  = System.getProperty("user.dir") + "/test-output/ExtentReport.html";
        ExtentSparkReporter spark = new ExtentSparkReporter(reportpath);
        spark.config().setTheme(Theme.STANDARD);
       // spark.config().setTheme(Theme.DARK);
        spark.config().setDocumentTitle("SDET Framework Test Report");
        spark.config().setReportName("Automation Test Results");
        spark.config().setTimeStampFormat("dd MMM yyyy HH:mm:ss");

        ExtentReports reports = new ExtentReports();
        reports.attachReporter(spark);

        reports.setSystemInfo("Tester",      "Kaushal Sharma");
        reports.setSystemInfo("Project",     "SDET Framework");
        reports.setSystemInfo("Environment", "Staging");
        reports.setSystemInfo("Browser",     "Chrome");
        reports.setSystemInfo("OS", System.getProperty("os.name"));

        System.out.println("✅ Extent Report initialized: " + reportpath);
        return reports;

    }

    public static void flush() {
        if (extent != null) {
            extent.flush();
            System.out.println("✅ Extent Report flushed to file");
        }
    }
}
