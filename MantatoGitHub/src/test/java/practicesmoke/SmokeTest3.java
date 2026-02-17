package practicesmoke;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.SAI.webdriverutility.WebdriverUtility;
import com.salesandinventory.baseutility.Baseclass;
import com.salesandinventory.excelutility.ExcelUtility;
import com.salesandinventory.fileutility.FileUtility;
import com.salesandinventory.javautility.JavaUtility;
import com.salesandinventory.objectrepository.HomePageSAI;
import com.salesandinventory.objectrepository.SupplierdetailsPage;
@Listeners(com.SAI.listnerImplimentation.ListenerImplimentaion.class)
public class SmokeTest3 extends Baseclass {
	@Test
public void createSupplier() throws Throwable
{
		FileUtility fu=new FileUtility();
		ExcelUtility eu=new ExcelUtility();
		String companyname =eu.readthedatafromexcel("smoke",1, 0);
		String phonenum =eu.readthedatafromexcel("smoke",1, 1);
		JavaUtility ju=new JavaUtility();
		int n =ju.getrandomnumber(100);
	
		HomePageSAI hpsai=new HomePageSAI(driver);
		hpsai.getSupplierlink().click();
        SupplierdetailsPage sdp=new SupplierdetailsPage(driver);
        sdp.getSupplierPlusbtn().click();
        sdp.getCompanynamesupplier().sendKeys(companyname+n);
        
        WebElement proviance = sdp.getSupplierprovinceselect();
        WebdriverUtility wdu=new WebdriverUtility();
        wdu.selectby(proviance, 12);
        
        WebElement cityname = sdp.getSuppliercityselect();
        wdu.selectby(cityname, 12);
        sdp.getSupplierphonenumtxtfld().sendKeys(phonenum);
        sdp.getSuppliersavebtn().click();
        sdp.getSuppliersearchtxtfld().sendKeys(companyname+n);
        

        String actres = sdp.getActualsuppliername().getText();
        Assert.assertEquals(actres, companyname+n);
        System.out.println(actres);

         hpsai.logoutsai();

       wdu.verifyPage(driver, "login.php");


}
	
	


}
