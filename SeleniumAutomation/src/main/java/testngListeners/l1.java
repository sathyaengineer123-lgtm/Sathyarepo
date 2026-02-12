package testngListeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class l1 implements ITestListener
{
	@Override
	public void onTestSuccess(ITestResult result) 
	{
		System.out.print("Success");
	}
	@Override
	public void onTestFailure(ITestResult result) 
	{
		System.out.print("Failure");
	}
	@Override
	public void onStart(ITestContext context) 
	{
		System.out.print("Started");
	}
	@Override
	public void onFinish(ITestContext context) 
	{
		System.out.print("Finished");
	}
}
