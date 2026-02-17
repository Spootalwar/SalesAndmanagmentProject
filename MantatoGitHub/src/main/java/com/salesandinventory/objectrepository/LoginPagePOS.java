package com.salesandinventory.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.SAI.webdriverutility.WebdriverUtility;

public class LoginPagePOS {
	WebDriver driver;
	@FindBy(name = "user")
	private WebElement un2;
	@FindBy(name = "password")
	private WebElement pwd2;
	@FindBy(name = "btnlogin")
	private WebElement loginbtn2;
	public WebElement getUn2() {
		return un2;
	}
	public WebElement getPwd2() {
		return pwd2;
	}
	public WebElement getLoginbtn2() {
		return loginbtn2;
	}
	public LoginPagePOS(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void loginPOS(String un,String pwd)
	{
		un2.sendKeys(un);
		pwd2.sendKeys(pwd);
		loginbtn2.click();
//		WebdriverUtility wdu=new WebdriverUtility();
//		wdu.alertaccept(driver);
	}
	
}
