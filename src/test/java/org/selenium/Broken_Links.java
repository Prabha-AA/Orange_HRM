package org.selenium;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Broken_Links {
	
	public static void main(String[] args) {
		
	WebDriver driver=new ChromeDriver();
	driver.get("https://automatenow.io/http-response-codes-in-api-testing/");
	List<WebElement> li=driver.findElements(By.tagName("a"));
	System.out.println(li.size());
	int count=0;
	for (WebElement ele : li) {
		String s=ele.getAttribute("href");
		
	
	if(s==null||s.isEmpty()) {
		System.out.println(s);
		continue;
	}
	try {
		URL u=new URL(s);
		HttpURLConnection h=(HttpURLConnection)u.openConnection();
		h.connect();
	
	if(h.getResponseCode()>=400) {
		System.out.println(s);
		count++;
	}
	}
	catch(Exception e) {
	

}
}
	System.out.println(count);
	driver.quit();
	}}