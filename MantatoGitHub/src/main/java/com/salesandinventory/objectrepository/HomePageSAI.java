package com.salesandinventory.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePageSAI {
	@FindBy(id = "userDropdown")
	private WebElement profiledd;
	@FindBy(xpath =  "//i[contains(@class,'fas fa-sign-out-alt fa-sm ')]")
	private WebElement logoutdd;
	@FindBy(xpath =  "(//a[text()='Logout'])[1]")
	private WebElement logoutbtndd;
	@FindBy(xpath = "//span[text()='Product']")
	private WebElement prodmodlink;
	@FindBy(xpath = "//span[text()='Employee']")
	private WebElement employeelink;
	@FindBy(xpath = "//span[text()='Accounts']")
	private WebElement accountlink;
	@FindBy(xpath = "//span[text()='Inventory']")
	private WebElement inventorylink;
	@FindBy(xpath = "//span[text()='Supplier']")
	private WebElement supplierlink;
	@FindBy(xpath = "//span[text()='Transaction']")
	private WebElement transactionlink;
	
	
	public WebElement getTransactionlink() {
		return transactionlink;
	}
	public WebElement getInventorylink() {
		return inventorylink;
	}
	public WebElement getSupplierlink() {
		return supplierlink;
	}
	public WebElement getEmployeelink() {
		return employeelink;
	}
	public WebElement getAccountlink() {
		return accountlink;
	}
	public WebElement getProdmodlink() {
		return prodmodlink;
	}
	public HomePageSAI(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement getProfiledd() {
		return profiledd;
	}
	public WebElement getLogoutdd() {
		return logoutdd;
	}
	public WebElement getLogoutbtndd() {
		return logoutbtndd;
	}
	public void logoutsai() throws Throwable
	{
		profiledd.click();
		logoutdd.click();
		Thread.sleep(2000);
		logoutbtndd.click();
	}
	

}
