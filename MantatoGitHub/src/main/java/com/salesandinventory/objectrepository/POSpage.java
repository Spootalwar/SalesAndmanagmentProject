package com.salesandinventory.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POSpage {
	@FindBy(xpath = "//a[text()='Keyboard']")
	private WebElement prodcategory;
	@FindBy(xpath = "//form[@action='pos.php?action=add&id=4']/descendant::input[@value='Add']")
    private WebElement addbtn;
	@FindBy(name =   "customer")
	private WebElement custselect;
	@FindBy(xpath = "//button[text()='SUBMIT']")
	private WebElement submitbtn;
	@FindBy(xpath = "//div[@class='modal-body']/descendant::input[@class='form-control text-right']")
	private WebElement amttxtfld;
	@FindBy(xpath = "//button[text()='PROCEED TO PAYMENT']")
	private WebElement paymentbtn;
	@FindBy(xpath = "//img[@class='img-profile rounded-circle']")
	private WebElement profilelogoutimg;
	@FindBy(xpath = "//a[@data-target='#logoutModal']")
	private WebElement logoutdropdown;
	@FindBy(xpath = "(//div[@class='modal-content']/descendant::a[text()='Logout'])[1]")
	private WebElement logout;
	@FindBy(xpath = "//i[@class='fas fa-fw fa-trash']")
	private WebElement proddeletefromcart;
	
	public WebElement getProddeletefromcart() {
		return proddeletefromcart;
	}
	public POSpage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement getProdcategory() {
		return prodcategory;
	}
	public WebElement getAddbtn() {
		return addbtn;
	}
	public WebElement getCustselect() {
		return custselect;
	}
	public WebElement getSubmitbtn() {
		return submitbtn;
	}
	public WebElement getAmttxtfld() {
		return amttxtfld;
	}
	public WebElement getPaymentbtn() {
		return paymentbtn;
	}
	public WebElement getProfilelogoutimg() {
		return profilelogoutimg;
	}
	public WebElement getLogoutdropdown() {
		return logoutdropdown;
	}
	public WebElement getLogout() {
		return logout;
	}
	public void logout()
	{
		profilelogoutimg.click();
		logoutdropdown.click();
		logout.click();
	}
	
	
	
	
	
}
