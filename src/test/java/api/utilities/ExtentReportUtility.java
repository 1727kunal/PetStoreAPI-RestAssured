package api.utilities;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportUtility implements ITestListener,ISuiteListener {
	
	ExtentSparkReporter sparkReporter;
	ExtentReports extentReport;
	ExtentTest test;
	
	@Override
	public void onStart(ISuite suite) {
		String reportDate= "PetStore_"+new SimpleDateFormat("dd.MMM.yyyy.hh.mm.ss").format(new Date());
		String reportPath = "C:\\Users\\admin\\Eclipse-Workspace-3\\PetStoreAPI\\Reports\\"+reportDate+".html";
		sparkReporter = new ExtentSparkReporter(reportPath);
		sparkReporter.config().setDocumentTitle("Pet Store APIs");
		sparkReporter.config().setTheme(Theme.DARK);
		
		extentReport = new ExtentReports();
		extentReport.attachReporter(sparkReporter);
		extentReport.setSystemInfo("OS", "Windows");
		extentReport.setSystemInfo("ENV", "QA");
		extentReport.setSystemInfo("Team Member", "Kunal");
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		test = extentReport.createTest(result.getName());
		test.log(Status.PASS, "Test case passed successfully");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		test = extentReport.createTest(result.getName());
		test.log(Status.FAIL, "Test case failed");
		test.info(result.getThrowable());
	}

	@Override
	public void onTestSkipped(ITestResult result) {

	}
	
	@Override
	public void onFinish(ISuite suite) {
		extentReport.flush();
	}

}
