package practiceIntegration;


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
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.SAI.webdriverutility.WebdriverUtility;
import com.salesandinventory.baseutility.Baseclass;
import com.salesandinventory.excelutility.ExcelUtility;
import com.salesandinventory.fileutility.FileUtility;
import com.salesandinventory.javautility.JavaUtility;
import com.salesandinventory.objectrepository.AccountdetailPage;
import com.salesandinventory.objectrepository.EmployeedetailPage;
import com.salesandinventory.objectrepository.HomePageSAI;
import com.salesandinventory.objectrepository.LoginPageSAI;
@Listeners(com.SAI.listnerImplimentation.ListenerImplimentaion.class)
public class Integration2Test extends Baseclass {
	@Test
public void createUserwithEmployee() throws Throwable
{   FileUtility fu=new FileUtility();
   
	String un2 = fu.readdatafromproperty("un2");
	String pwd2 = fu.readdatafromproperty("pwd2");
	ExcelUtility eu=new ExcelUtility();
	String firstname =eu.readthedatafromexcel("integration",1, 0);
	String lastname =eu.readthedatafromexcel("integration",1, 1);
	String mail =eu.readthedatafromexcel("integration",1, 2);
	JavaUtility ju=new JavaUtility();
	long pn = ju.getrandomphone();
	int n = ju.getrandomnumber(20);
	HomePageSAI hpsai=new HomePageSAI(driver);
	hpsai.getEmployeelink().click();
	EmployeedetailPage edp=new EmployeedetailPage(driver);
	edp.getEmployeeplusbtn().click();
	Thread.sleep(2000);
	edp.getFirstnametxtfld().sendKeys(firstname+n);
	edp.getLastnametxtfld().sendKeys(lastname+n);
	
	WebElement gender = edp.getGenderselect();
	
	WebdriverUtility wdu=new WebdriverUtility();
	wdu.selectby(gender, "Male");
	edp.getMailtxtfd().sendKeys(mail);
    edp.getPhnotxtfld().sendKeys(""+pn);
  
    WebElement job =   edp.getJobselect();
    wdu.selectby(job,2);
   
   WebElement date = edp.getDate();
   date.click();
   date.sendKeys("02022026");
  
  WebElement province =  edp.getProvincesel();
  wdu.selectby(province,10);
  edp.getCitysele();
 WebElement city = edp.getCitysele();
 wdu.selectby(city,10);
 edp.getSucessbtn().click();  
 hpsai.getAccountlink().click();
AccountdetailPage adp=new AccountdetailPage(driver);
adp.getAccountplusbtn().click();

WebElement selemployee =adp.getEmployeeselect();
wdu.selectbypartialvisible(selemployee, firstname);
String str = String.valueOf(pn);
 adp.getUnametxfld().sendKeys("hi"+str);
 String un = "hi"+str;
adp.getPasswrdtxfld().sendKeys("hello"+str);
String pwd = "hello"+str;
adp.getAcctsucessbtn().click();
Thread.sleep(2000);
hpsai.logoutsai();

Thread.sleep(2000);
LoginPageSAI lpsai=new LoginPageSAI(driver);
Thread.sleep(2000);
lpsai.login(un,pwd);
Thread.sleep(2000);
driver.switchTo().alert().accept();
wdu.verifyPage(driver, "pos.php");

}
}
