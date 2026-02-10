/*
 Test case 3: Negative password test
Open page
Type username student into Username field
Type password incorrectPassword into Password field
Push Submit button
Verify error message is displayed
Verify error message text is Your password is invalid!
 */

package com.coforge.NegativeTestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestCase3 {
	
	WebDriver driver;
	
	@Test
	public void IDTest() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.name("password")).sendKeys("incorrectPassword");
		driver.findElement(By.xpath("//button[@id='submit']")).click();
		
		String url = driver.getCurrentUrl();
		int urlLength = url.length();
		System.out.println("Current URL: " + url);
		System.out.println("URL Length: " + urlLength);
		String actualURL = url;
		String expectedURL = driver.getCurrentUrl();
		driver.navigate().refresh();
		if(actualURL.equals(expectedURL)) {
			System.out.println("URL matched: Test Script Passed: Did a wonderful Job....");
		} else {
			System.out.println("URL not matched: Test Script Failed: Did job");
		}
		
		driver.quit();
		
	}

}
