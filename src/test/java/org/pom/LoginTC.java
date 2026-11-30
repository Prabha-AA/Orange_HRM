package org.pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTC {
	
WebDriver driver;
	
	@BeforeClass
	public void setup() {
		
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	@Test
	public void login() {
		// TODO Auto-generated method stub
   Locators l=new Locators(driver);
   l.fnc1("Admin");
   l.fnc2("admin123");
   l.fnc3();
	}
	
	@AfterClass
	public void teardown() {
		driver.close();
	}
	

}
