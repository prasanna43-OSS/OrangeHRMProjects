package com.orangehrm.test;



import org.testng.annotations.Test;

import com.oragerhrm.base.BaseClass;

public class DummyTest2 extends BaseClass {
	@Test
	public void dummyTest() {
		
		String title = driver.getTitle();
		assert title.equals("OrangeHRM"):"Test Failed - Title is not matched";
		System.out.println("Test Passed - Title is matched");
	}

}
