package com.salesandinventory.baseutility;

import java.sql.SQLException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.SAI.webdriverutility.WebdriverUtility;
import com.salesandinventory.fileutility.FileUtility;
import com.salesandinventory.javautility.JavaUtility;
import com.salesandinventory.objectrepository.HomePageSAI;
import com.salesandinventory.objectrepository.LoginPageSAI;
import com.salesandinventory.objectrepository.ProductDetailPage;




public class Baseclass2 {
	public WebDriver driver=null;
	public FileUtility fu=new FileUtility();
	public HomePageSAI hpsai=new HomePageSAI(driver);
	public ProductDetailPage pdp=new ProductDetailPage(driver);
	public WebdriverUtility wdu=new WebdriverUtility();
	
	public JavaUtility ju=new JavaUtility();
	
	
	@BeforeSuite()
	public void configBS() throws SQLException {
		Reporter.log("@BeforeSuite", true);
	}
	
	@BeforeClass()
	public void configBC() throws Throwable {
		Reporter.log("@BeforeClass", true);
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--incognito");
		driver=new ChromeDriver(opt);
	}

	@BeforeMethod()
	public void configBM() throws Throwable {
		Reporter.log("@BeforeMethod", true);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		String url = fu.readdatafromproperty("url");
		driver.get(url);
		
		String un1 = fu.readdatafromproperty("un2");
	    String pwd1 = fu.readdatafromproperty("pwd2");
	    System.out.println(un1);
	    System.out.println(pwd1);
		/*
		 * lpsai.getUname().sendKeys(un1); lpsai.getPassword().sendKeys(pwd1);
		 * lpsai.getLoginbtn().click();
		 */
	    LoginPageSAI lpsai=new LoginPageSAI(driver);
	    Thread.sleep(2000);
	    lpsai.login(un1, pwd1);
		Thread.sleep(2000);
		wdu.alertaccept(driver);
	}
	@AfterMethod()
	public void configAM() throws Throwable {
		Reporter.log("@AfterMethod",true);
	}
	@AfterClass()
	public void configAC() {
		Reporter.log("@AfterClass",true);
		driver.quit();
	}
	@AfterSuite()
	public void configAS() throws SQLException {
		Reporter.log("@AfterSuite",true);
		
	}
		
		
	
}
