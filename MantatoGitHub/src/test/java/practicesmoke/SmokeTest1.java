package practicesmoke;


import java.time.Duration;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.SAI.webdriverutility.WebdriverUtility;
import com.salesandinventory.baseutility.Baseclass;
import com.salesandinventory.fileutility.FileUtility;
import com.salesandinventory.objectrepository.HomePageSAI;
import com.salesandinventory.objectrepository.LoginPageSAI;
@Listeners(com.SAI.listnerImplimentation.ListenerImplimentaion.class)
public class SmokeTest1 extends Baseclass {
	@Test
	public void inventorybuttonEnable() throws Throwable {
		
		boolean inventory = driver.findElement(By.xpath("//span[text()='Inventory']")).isEnabled();
		Assert.assertEquals(true, inventory);
		System.out.println(inventory);
		HomePageSAI hpsai=new HomePageSAI(driver);
		hpsai.logoutsai();
		WebdriverUtility wdu=new WebdriverUtility();
		wdu.verifyPage(driver, "login.php");
		
		
		
		
		
		
	}

}
