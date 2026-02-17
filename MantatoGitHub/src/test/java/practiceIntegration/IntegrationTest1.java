package practiceIntegration;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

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
import com.salesandinventory.objectrepository.LoginPageSAI;
import com.salesandinventory.objectrepository.ProductDetailPage;
@Listeners(com.SAI.listnerImplimentation.ListenerImplimentaion.class)
public class IntegrationTest1 extends Baseclass{
	@Test
	public void productPriceChange() throws Throwable
	{   
        long pn = ju.getRandom4DigitNumber();
        HomePageSAI hpsai=new HomePageSAI(driver);
		hpsai.getProdmodlink().click();
		ProductDetailPage pdp=new ProductDetailPage(driver);
		pdp.getDetailaction().click();
		pdp.getEditbtn().click();
		WebElement price = pdp.getPrice();
		price.clear();
		price.sendKeys(""+pn);
		WebElement category = pdp.getCategory();
		wdu.selectby(category,2);
		pdp.getUpdatebtn().click();
		wdu.externalwaitAlert(driver);
		wdu.alertaccept(driver);
		String str = String.valueOf(pn);
		pdp.getSearchtxtfld().sendKeys(str);
		Thread.sleep(2000);
		String actpri = pdp.getActprice().getText();
	
		Assert.assertEquals(str,actpri);
		
		wdu.verifyPage(driver,"login.php");
		



		
		
	}

}
