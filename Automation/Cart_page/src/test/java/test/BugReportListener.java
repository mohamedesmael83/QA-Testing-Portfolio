package test;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BugReportListener implements ITestListener {

    private static final String REPORTS_DIR = "bug-reports";
    private static final String SCREENSHOTS_DIR = "screenshots";

    // مرّر الـ WebDriver هنا من BaseTest أو Test كلاس عند بدء التشغيل
    public static WebDriver driver;

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String className = result.getTestClass().getName();
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));

        String screenshotPath = takeScreenshot(testName + "_" + timestamp);
        String errorMessage = (result.getThrowable() != null) ? result.getThrowable().toString() : "No exception message";
        String stackTrace = getStackTracePreview(result.getThrowable());

        String reportContent = buildBugReport(testName, className, timestamp, errorMessage, stackTrace, screenshotPath);
        saveBugReportFile(testName + "_" + timestamp, reportContent);
    }

    private String takeScreenshot(String filePrefix) {
        if (driver == null) {
            return "Driver is null - screenshot not captured";
        }
        try {
            Path dirPath = Paths.get(SCREENSHOTS_DIR);
            Files.createDirectories(dirPath);

            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path destPath = dirPath.resolve(filePrefix + ".png");
            Files.copy(srcFile.toPath(), destPath, StandardCopyOption.REPLACE_EXISTING);
            return destPath.toAbsolutePath().toString();
        } catch (Exception e) {
            return "Failed to capture screenshot: " + e.getMessage();
        }
    }

    private String getStackTracePreview(Throwable throwable) {
        if (throwable == null) return "N/A";
        StringBuilder sb = new StringBuilder();
        StackTraceElement[] elements = throwable.getStackTrace();
        int limit = Math.min(elements.length, 6);
        for (int i = 0; i < limit; i++) {
            sb.append("  at ").append(elements[i].toString()).append("\n");
        }
        return sb.toString();
    }

    private String buildBugReport(String testName, String className, String timestamp,
                                  String errorMessage, String stackTrace, String screenshotPath) {
        return "==================================================\n" +
                "AUTOMATED BUG REPORT\n" +
                "==================================================\n" +
                "Title          : Test failed in [" + className + "." + testName + "]\n" +
                "Timestamp      : " + timestamp + "\n" +
                "Severity       : High (Auto-detected test failure)\n" +
                "Status         : New\n\n" +
                "Actual Result  :\n" +
                errorMessage + "\n\n" +
                "Top Stack Trace:\n" +
                stackTrace + "\n" +
                "Screenshot     :\n" +
                screenshotPath + "\n" +
                "==================================================\n";
    }

    private void saveBugReportFile(String fileName, String content) {
        try {
            Path dirPath = Paths.get(REPORTS_DIR);
            Files.createDirectories(dirPath);

            File reportFile = dirPath.resolve("BugReport_" + fileName + ".txt").toFile();
            try (FileWriter writer = new FileWriter(reportFile)) {
                writer.write(content);
            }
            System.out.println("Bug report generated: " + reportFile.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Failed to write bug report: " + e.getMessage());
        }
    }

    @Override public void onStart(ITestContext context) {}
    @Override public void onFinish(ITestContext context) {}
    @Override public void onTestStart(ITestResult result) {}
    @Override public void onTestSuccess(ITestResult result) {}
    @Override public void onTestSkipped(ITestResult result) {}
    @Override public void onTestFailedButWithinSuccessPercentage(ITestResult result) {}
}