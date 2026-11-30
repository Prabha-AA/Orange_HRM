package org.practice;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listens1 implements ITestListener {
	
	public void onTestStart(ITestResult result) {
	    // not implemented
		
		System.out.println("started");
	  }

	  
	  public void onTestSuccess(ITestResult result) {
	    // not implemented
		  System.out.println("succeed");
	  }

	  
	  public void onTestFailure(ITestResult result) {
	    // not implemented
		  System.out.println("failed");
	  }

	  
	  public void onTestSkipped(ITestResult result) {
	    // not implemented
		  System.out.println("skipped");
	  }

	 
	  
	  public void onStart(ITestContext context) {
	    // not implemented
		  System.out.println("execution started");
	  }

	  
	  public void onFinish(ITestContext context) {
	    // not implemented
		  System.out.println("finished");
	  }

}
