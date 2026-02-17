package com.salesandinventory.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EmployeedetailPage {
	@FindBy(xpath = "//i[@class='fas fa-fw fa-plus']")
	private WebElement employeeplusbtn;
	@FindBy(xpath = "//form[@action='emp_transac.php?action=add']/descendant::input[@placeholder='First Name']")
	private WebElement firstnametxtfld;
	@FindBy(xpath = "//form[@action='emp_transac.php?action=add']/descendant::input[@placeholder='Last Name']")
	private WebElement lastnametxtfld;
	@FindBy(name =  "gender")
	private WebElement genderselect;
	public WebElement getFirstnametxtfld() {
		return firstnametxtfld;
	}
	public WebElement getLastnametxtfld() {
		return lastnametxtfld;
	}
	public WebElement getGenderselect() {
		return genderselect;
	}
	public WebElement getMailtxtfd() {
		return mailtxtfd;
	}
	public WebElement getPhnotxtfld() {
		return phnotxtfld;
	}
	public WebElement getJobselect() {
		return jobselect;
	}
	public WebElement getDate() {
		return date;
	}
	public WebElement getProvincesel() {
		return provincesel;
	}
	public WebElement getCitysele() {
		return citysele;
	}
	public WebElement getSucessbtn() {
		return sucessbtn;
	}
	@FindBy(name =  "email")
	private WebElement mailtxtfd;
	@FindBy(xpath = "//form[@action='emp_transac.php?action=add']/descendant::input[@placeholder='Phone Number']")
	private WebElement phnotxtfld;
	@FindBy(name = "jobs")
	private WebElement jobselect;
	@FindBy(id =  "FromDate")
	private WebElement date;
	@FindBy(id =  "province")
	private WebElement provincesel;
	@FindBy(id =  "city")
	private WebElement citysele;
	@FindBy(xpath = "//form[@action='emp_transac.php?action=add']/descendant::button[@class='btn btn-success']")
	private WebElement sucessbtn;
	
	public EmployeedetailPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public WebElement getEmployeeplusbtn() {
		return employeeplusbtn;
	}

}
