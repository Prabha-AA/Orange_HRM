package org.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Locators {
	
	WebDriver driver;
	
	//Constructor--->
	public Locators(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
	}
	
	//Locators
	
		// TODO Auto-generated method stub
    By user=By.xpath("//*[@name='username']");
    By pass=By.xpath("//*[@name='password']");
    By login=By.xpath("//*[@type='submit']");
	
	
	//Actions
	public void fnc1(String data1) {
		driver.findElement(user).sendKeys(data1);
	}
	
	public void fnc2(String data2) {
		driver.findElement(pass).sendKeys(data2);
	}
	
	public void fnc3() {
		driver.findElement(login).click();
	}

}
