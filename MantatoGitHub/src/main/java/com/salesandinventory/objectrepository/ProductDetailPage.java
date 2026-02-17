package com.salesandinventory.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailPage {
	@FindBy(xpath = "(//tr[@class='odd'])[1]/descendant::a[@data-toggle='dropdown']")
	private WebElement detailaction;
	@FindBy(xpath = "//ul[@class='dropdown-menu text-center show']")
	private WebElement editbtn;
	@FindBy(name = "price")
	private WebElement pricetxtfld;
	@FindBy(name =  "price")
	private WebElement price;
	@FindBy(name =  "category")
	private WebElement category;
	@FindBy(xpath = "//button[@class='btn btn-warning btn-block']")
	private WebElement updatebtn;
	@FindBy(xpath = "//input[@type='search']")
	private WebElement searchtxtfld;
	@FindBy(xpath = "//tr[@class='odd']/child::td[3]")
	private WebElement actprice;
	@FindBy(xpath = "//tr[@class='odd']/child::td[2]")
	private WebElement actproduct;
	@FindBy(xpath = "//i[@class='fas fa-fw fa-plus']")
	private WebElement productplus;
	@FindBy(xpath = "//form[@action='pro_transac.php?action=add']/descendant::input[@placeholder='Product Code']")
	private WebElement productcodetxtfld;
	@FindBy(xpath = "//form[@action='pro_transac.php?action=add']/descendant::input[@placeholder='Name']")
	private WebElement productnametxtfld;
	@FindBy(xpath = "//form[@action='pro_transac.php?action=add']/descendant::textarea[@placeholder='Description']")
	private WebElement proddescriptiontxtfld;
	@FindBy(xpath = "//form[@action='pro_transac.php?action=add']/descendant::input[@placeholder='Quantity']")
	private WebElement prodquantitytxtfld;
	@FindBy(xpath = "//form[@action='pro_transac.php?action=add']/descendant::input[@placeholder='On Hand']")
	private WebElement prodonhand;
	@FindBy(xpath = "//form[@action='pro_transac.php?action=add']/descendant::input[@placeholder='Price']")
	private WebElement proprice;
	@FindBy(name = "category")
	private WebElement selectprodcategory;
	@FindBy(name = "supplier")
	private WebElement selectprodsupplier;
	@FindBy(xpath = "//form[@action='pro_transac.php?action=add']/descendant::input[@placeholder='Date Stock In']")
	private WebElement productdate;
	@FindBy(xpath = "//form[@action='pro_transac.php?action=add']/descendant::button[@class='btn btn-success']")
	private WebElement prodsavebtn;
	
	
	
	public WebElement getProdonhand() {
		return prodonhand;
	}
	public WebElement getProprice() {
		return proprice;
	}
	public WebElement getSelectprodcategory() {
		return selectprodcategory;
	}
	public WebElement getSelectprodsupplier() {
		return selectprodsupplier;
	}
	public WebElement getProductdate() {
		return productdate;
	}
	public WebElement getProdsavebtn() {
		return prodsavebtn;
	}
	public WebElement getProductcodetxtfld() {
		return productcodetxtfld;
	}
	public WebElement getProductnametxtfld() {
		return productnametxtfld;
	}
	public WebElement getProddescriptiontxtfld() {
		return proddescriptiontxtfld;
	}
	public WebElement getProdquantitytxtfld() {
		return prodquantitytxtfld;
	}
	public WebElement getProductplus() {
		return productplus;
	}
	public WebElement getActproduct() {
		return actproduct;
	}
	public WebElement getSearchtxtfld() {
		return searchtxtfld;
	}
	public WebElement getActprice() {
		return actprice;
	}
	public WebElement getUpdatebtn() {
		return updatebtn;
	}
	public ProductDetailPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement getDetailaction() {
		return detailaction;
	}
	public WebElement getEditbtn() {
		return editbtn;
	}
	public WebElement getPricetxtfld() {
		return pricetxtfld;
	}
	public WebElement getPrice() {
		return price;
	}
	public WebElement getCategory() {
		return category;
	}
	

}
