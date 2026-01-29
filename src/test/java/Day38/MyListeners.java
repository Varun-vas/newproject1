package Day38;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListeners implements ITestListener 
{

	public void onTestStart(ITestResult result)
	{
	    System.out.println("On test started....");
	  }
	
	
	public void onTestSuccess(ITestResult result)
	{
	    System.out.println("On test success....");
	  }
	
	
	public void onTestFailure(ITestResult result)
	{
	    System.out.println("On test Failure");
	  }
	
	
	public void onTestSkipped(ITestResult result)
	{
	    System.out.println("On test skipped....");
	  }
	
	
	public void onFinish(ITestContext context)
	{
	    System.out.println("On test finish....");
	  }
	
	
	
}
