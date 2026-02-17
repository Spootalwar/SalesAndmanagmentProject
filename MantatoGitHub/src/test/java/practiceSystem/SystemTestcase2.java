package practiceSystem;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.SAI.webdriverutility.WebdriverUtility;
import com.salesandinventory.baseutility.Baseclass2;
import com.salesandinventory.excelutility.ExcelUtility;
import com.salesandinventory.fileutility.FileUtility;
import com.salesandinventory.objectrepository.HomePageSAI;
import com.salesandinventory.objectrepository.LoginPageSAI;
import com.salesandinventory.objectrepository.POSpage;
import com.salesandinventory.objectrepository.TransactionDetailPage;
@Listeners(com.SAI.listnerImplimentation.ListenerImplimentaion.class)
public class SystemTestcase2 extends Baseclass2{
	@Test
	 public void verifycustomerTransaction() throws Throwable
	 {
		
		ExcelUtility eu=new ExcelUtility();
		String customername = eu.readthedatafromexcel("system",1,8);
		FileUtility fu=new FileUtility();
		String un1 = fu.readdatafromproperty("un1");
		String pwd1 = fu.readdatafromproperty("pwd1");
		POSpage pp=new POSpage(driver);
		pp.getProdcategory().click();
		pp.getAddbtn().click();
		WebElement customer = pp.getCustselect();
		wdu.selectbyvisible(customer, customername);
		pp.getSubmitbtn().click();
		pp.getAmttxtfld().sendKeys("5000");
		pp.getPaymentbtn().click();
		Thread.sleep(3000);
		WebdriverUtility wdu=new WebdriverUtility();
		wdu.alertaccept(driver);
		pp.logout();
		LoginPageSAI lpsai=new LoginPageSAI(driver);
		lpsai.login(un1,pwd1);
		Thread.sleep(3000);
		
		wdu.alertaccept(driver);
		HomePageSAI hpsai=new HomePageSAI(driver);
		hpsai.getTransactionlink().click();
		TransactionDetailPage tdp=new TransactionDetailPage(driver);
		tdp.getTransactionsearchtxtfld().sendKeys(customername);
		tdp.getSelectview().click();
		String realcust = tdp.getVerifycustomeronhistory().getText();
		System.out.println(realcust);
		Assert.assertEquals(customername, realcust);
		pp.logout();
		
		
		
	 }
	
	

}
