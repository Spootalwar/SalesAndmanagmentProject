package com.SAI.webdriverutility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebdriverUtility {
	

	public void verifyPage(WebDriver driver,String partialurl)
	{
		Set<String> allwind = driver.getWindowHandles();
		for (String wind : allwind) {
			
			//String expected = "login.php";
			String expected=partialurl;
			
			String acturl = driver.switchTo().window(wind).getCurrentUrl();
			if(acturl.contains(expected))
			{
				System.out.println( partialurl+"page is displayed");
			}
			else {
				System.out.println( partialurl+ "page is not displayed");
			}
			
		}
	}
	public void alertaccept(WebDriver driver)
	{
		driver.switchTo().alert().accept();
	}
	public void selectby(WebElement ele,int n)
	{
		Select s=new Select(ele);
		s.selectByIndex(n);
	}
	public void selectby(WebElement ele,String value)
	{
		Select s=new Select(ele);
		s.selectByValue(value);
	}
	public void selectbyvisible(WebElement ele,String value)
	{
		Select s=new Select(ele);
		s.selectByVisibleText(value);
	}
	public void selectbypartialvisible(WebElement ele,String value)
	{
		Select s=new Select(ele);
		s.selectByContainsVisibleText(value);
	}
	public void externalwaitAlert(WebDriver driver)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(6));
		wait.until(ExpectedConditions.alertIsPresent());
		
	}
	

}
