package practiceIntegration;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.SAI.webdriverutility.WebdriverUtility;
import com.salesandinventory.baseutility.Baseclass2;
import com.salesandinventory.excelutility.ExcelUtility;
import com.salesandinventory.fileutility.FileUtility;
import com.salesandinventory.objectrepository.POSpage;
@Listeners(com.SAI.listnerImplimentation.ListenerImplimentaion.class)
public class Integration3Test extends Baseclass2 {
	@Test
	public void poscustomker() throws Throwable
	{
		ExcelUtility eu=new ExcelUtility();
		String customer =eu.readthedatafromexcel("integration",1, 5);
		FileUtility fu=new FileUtility();	
		POSpage pp=new POSpage(driver);
		pp.getProdcategory().click();
		pp.getAddbtn().click();
		WebElement custname = pp.getCustselect();
		WebdriverUtility wdu=new WebdriverUtility();
		wdu.selectbyvisible(custname, customer);
		pp.getSubmitbtn().click();
		Thread.sleep(2000);
		pp.getAmttxtfld().sendKeys("550");
		pp.getPaymentbtn().click();
		
		Thread.sleep(2000);
		wdu.alertaccept(driver);
		
		Thread.sleep(2000);
		pp.logout();
		wdu.verifyPage(driver,"pos.php");
		

	

	}

}
