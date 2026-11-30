package org.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Data_Provider {
	
	WebDriver driver;
	
	@BeforeTest
	public void setup() {
		
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
	}
	
	@Test(dataProvider="dp")
	public void login(String email,String pass) {
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.xpath("//*[@name='username']")).sendKeys(email);
		driver.findElement(By.xpath("//*[@type='password']")).sendKeys(pass);
		
		
	}
	
	@AfterTest
	public void teardown() {
		driver.quit();
	}
	
	@DataProvider(name="dp")
	public Object[][] datas(){
		
		Object[][] data= {{"Admin","admin123"},{"Admin1","admin321"}};
		return data;
		
	}
	

}
