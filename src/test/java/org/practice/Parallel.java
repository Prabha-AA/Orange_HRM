package org.practice;

import org.testng.annotations.Test;

import junit.framework.Assert;

public class Parallel {
	
	@Test
	public void pass() {
		Assert.assertEquals(false, false);
		System.out.println("passed");
	}
	
	@Test
	public void fail() {
		Assert.assertEquals(true, false);
		
	}
	
	@Test(dependsOnMethods="fail")
	public void skip() {
		System.out.println("skipped");
	}

}
