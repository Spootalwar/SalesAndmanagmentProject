package com.salesandinventory.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountdetailPage {
	@FindBy(xpath = "//i[@class='fas fa-fw fa-plus']")
	private WebElement accountplusbtn;
	@FindBy(name =  "empid")
	private WebElement employeeselect;
	@FindBy(xpath = "//form[@action='us_transac.php?action=add']/descendant::input[@placeholder='Username']")
	private WebElement unametxfld;
	@FindBy(xpath = "//form[@action='us_transac.php?action=add']/descendant::input[@placeholder='Password']")
	private WebElement passwrdtxfld;
	@FindBy(xpath = "//form[@action='us_transac.php?action=add']/descendant::button[@class='btn btn-success']")
	private WebElement acctsucessbtn;
	public AccountdetailPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public WebElement getAccountplusbtn() {
		return accountplusbtn;
	}
	public WebElement getEmployeeselect() {
		return employeeselect;
	}
	public WebElement getUnametxfld() {
		return unametxfld;
	}
	public WebElement getPasswrdtxfld() {
		return passwrdtxfld;
	}
	public WebElement getAcctsucessbtn() {
		return acctsucessbtn;
	}
	

}
