package ListenersUtilization;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClassUtility.BaseClass;

public class RetryAnalyserTest extends BaseClass{
	
	@Test(retryAnalyzer = ListenersUtility.RetryAnalyser.class)
	public void retry() {
		System.out.println("Test");
		Assert.fail();
	}
}
