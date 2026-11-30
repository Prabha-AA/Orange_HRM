package org.selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable {
	
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-table/");
		List<WebElement> col=driver.findElements(By.xpath("//table/thead/tr/th"));
		int cols=col.size();
		System.out.println(cols);
		List<WebElement> row=driver.findElements(By.xpath("//table/tbody/tr"));
		int rows=row.size();
		System.out.println(rows);
		
		for(int i=1;i<=rows;i++) {
			for (int j=1;j<=cols;j++) {
		
		String data=driver.findElement(By.xpath("//table/tbody/tr["+i+"]/td["+j+"]")).getText();
		//System.out.print(data+"\t");
		
		}
			
		//System.out.println();
			
		}
		
		String data1=driver.findElement(By.xpath("//table/tbody/tr[3]/td[3]")).getText();

		if(data1.equals("Any")) {
			String data2=driver.findElement(By.xpath("//table/tbody/tr[3]/td[5]")).getText();
			System.out.println(data2);
		}
		
		
	}

}
