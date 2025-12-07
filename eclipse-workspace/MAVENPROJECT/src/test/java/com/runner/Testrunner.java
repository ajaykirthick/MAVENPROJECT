package com.runner;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.utility.ReadExcelData;

public class Testrunner {
	public static void main(String[] args) {
		  
		  WebDriver driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  
		  driver.get("https://www.youtube.com");
		  
		  String searchbar = ReadExcelData.readParticularData(7,0);
		  
		  driver.findElement(By.id("search_query")).sendKeys(searchbar);
		  
		  WebElement searchbox=driver.findElement(By.name("search_query"));
		  searchbox.sendKeys(Keys.ENTER);
		  
		 }

}
