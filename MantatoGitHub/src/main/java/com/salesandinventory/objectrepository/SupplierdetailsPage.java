package com.salesandinventory.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SupplierdetailsPage {

@FindBy(xpath =  "//i[@class='fas fa-fw fa-plus']")
private WebElement supplierPlusbtn;
@FindBy(name =  "companyname")
private WebElement companynamesupplier;
@FindBy(id = "province")
private WebElement supplierprovinceselect;
@FindBy(id = "city")
private WebElement suppliercityselect;
@FindBy(name = "phonenumber")
private WebElement supplierphonenumtxtfld;
@FindBy(xpath =  "//form[@action='sup_transac.php?action=add']/descendant::button[@type='submit']")
private WebElement suppliersavebtn;
@FindBy(xpath =  "//input[@type='search']")
private WebElement suppliersearchtxtfld;
@FindBy(xpath =  "//tr[@class='odd']/child::td[@class='sorting_1']")
private WebElement actualsuppliername;
public SupplierdetailsPage(WebDriver driver)
{
PageFactory.initElements(driver, this);	
}
public WebElement getSupplierPlusbtn() {
	return supplierPlusbtn;
}
public WebElement getCompanynamesupplier() {
	return companynamesupplier;
}
public WebElement getSupplierprovinceselect() {
	return supplierprovinceselect;
}
public WebElement getSuppliercityselect() {
	return suppliercityselect;
}
public WebElement getSupplierphonenumtxtfld() {
	return supplierphonenumtxtfld;
}
public WebElement getSuppliersavebtn() {
	return suppliersavebtn;
}
public WebElement getSuppliersearchtxtfld() {
	return suppliersearchtxtfld;
}
public WebElement getActualsuppliername() {
	return actualsuppliername;
}



}
