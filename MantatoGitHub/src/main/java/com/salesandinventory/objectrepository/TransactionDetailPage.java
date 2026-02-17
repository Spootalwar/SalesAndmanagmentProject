package com.salesandinventory.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TransactionDetailPage {

	@FindBy(xpath = "//input[@type='search']")
	private WebElement transactionsearchtxtfld;
	@FindBy(xpath = "(//tr[@class='odd']/descendant::i[@class='fas fa-fw fa-th-list'])[1]")
	private WebElement selectview;
	@FindBy(xpath = "(//div[@class='col-sm-4 py-1']/child::h6[@class='font-weight-bold'])[1]")
	private WebElement verifycustomeronhistory;
	public TransactionDetailPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement getTransactionsearchtxtfld() {
		return transactionsearchtxtfld;
	}
	public WebElement getSelectview() {
		return selectview;
	}
	public WebElement getVerifycustomeronhistory() {
		return verifycustomeronhistory;
	}
	
}
