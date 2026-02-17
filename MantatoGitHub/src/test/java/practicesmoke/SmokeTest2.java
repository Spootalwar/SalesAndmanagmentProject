package practicesmoke;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import java.util.Set;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.SAI.webdriverutility.WebdriverUtility;
import com.salesandinventory.baseutility.Baseclass;
import com.salesandinventory.excelutility.ExcelUtility;
import com.salesandinventory.fileutility.FileUtility;
import com.salesandinventory.objectrepository.HomePageSAI;
import com.salesandinventory.objectrepository.ProductDetailPage;
@Listeners(com.SAI.listnerImplimentation.ListenerImplimentaion.class)
public class SmokeTest2 extends Baseclass{
	@Test
	public void searchProduct() throws InterruptedException, Throwable {
		FileUtility fu=new FileUtility();
		ExcelUtility eu=new ExcelUtility();
		
		String prod =eu.readthedatafromexcel("smoke",1, 2);
		HomePageSAI hpsai=new HomePageSAI(driver);
		hpsai.getProdmodlink().click();
		ProductDetailPage pdp=new ProductDetailPage(driver);
		pdp.getSearchtxtfld().sendKeys(prod);
		
		WebElement product = pdp.getActproduct();
		String name = product.getText();
		System.out.println(name);
		Assert.assertEquals(name, prod);
		hpsai.logoutsai();
		WebdriverUtility wdu=new WebdriverUtility();
		wdu.verifyPage(driver, "login.php");
		
	
	}

}
