package utility;


import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class Report {
	public static ExtentReports extent;
	public static ExtentTest logger;
	
  @BeforeSuite
  public void beforeSuite() {
	  extent=new ExtentReports("C:\\Users\\Administrator\\Documents\\Selenium demo\\VehicleInsurence\\ExtentReport\\report.html",true);
  }

  @AfterSuite
  public void afterSuite() {
	  extent.flush();
	  extent.close();
	  
	  
  }

}
