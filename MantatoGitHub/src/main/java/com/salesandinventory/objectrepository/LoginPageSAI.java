package com.salesandinventory.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.salesandinventory.fileutility.FileUtility;

public class LoginPageSAI {
	public WebDriver driver;
	//public LoginPageSAI lpsai=new LoginPageSAI(driver);
	public FileUtility fu=new FileUtility();
	@FindBy(name = "user")
	private WebElement uname;
	@FindBy(name = "password")
	private WebElement password;
	@FindBy(name = "btnlogin")
	private WebElement loginbtn;
	public LoginPageSAI(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	public WebElement getUname() {
		return uname;
	}


	public WebElement getPassword() {
		return password;
	}


	public WebElement getLoginbtn() {
		return loginbtn;
	}
public void login(String un,String pwd) throws Throwable
	{
		
	uname.sendKeys(un);
	password.sendKeys(pwd);
	 getLoginbtn().click();
	}
	
	
	
	

}
