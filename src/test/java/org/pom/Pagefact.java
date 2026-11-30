package org.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pagefact {

WebDriver driver;
	
	//Constructor--->
	public Pagefact(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//*[@name='username']") WebElement user;
	@FindBy(xpath="//*[@name='password']") WebElement pass;
	@FindBy(xpath="//*[@type='submit']") WebElement login;
	
	
	public void fnc1(String data1) {
		user.sendKeys(data1);
	}
	
	public void fnc2(String data2) {
		pass.sendKeys(data2);
	}
	
	public void fnc3() {
		login.click();
	}
}

