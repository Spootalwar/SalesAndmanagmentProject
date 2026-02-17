package practiceSystem;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.SAI.webdriverutility.WebdriverUtility;
import com.salesandinventory.baseutility.Baseclass;
import com.salesandinventory.excelutility.ExcelUtility;
import com.salesandinventory.fileutility.FileUtility;
import com.salesandinventory.javautility.JavaUtility;
import com.salesandinventory.objectrepository.HomePageSAI;
import com.salesandinventory.objectrepository.LoginPageSAI;
import com.salesandinventory.objectrepository.POSpage;
import com.salesandinventory.objectrepository.ProductDetailPage;
@Listeners(com.SAI.listnerImplimentation.ListenerImplimentaion.class)
public class SystemTestcase3 extends Baseclass {
	@Test
	public void changeProductPrice() throws Throwable
	{
		ExcelUtility eu=new ExcelUtility();
		FileUtility fu=new FileUtility();
		String un2 = fu.readdatafromproperty("un2");
		String pwd2 = fu.readdatafromproperty("pwd2");
		String productname = eu.readthedatafromexcel("system",1,1);
		String productdescription = eu.readthedatafromexcel("system",1,2);
		String quantity = eu.readthedatafromexcel("system",1,3);
		String onhand = eu.readthedatafromexcel("system",1,4);
		String price = eu.readthedatafromexcel("system",1,5);
		String dateofstock = eu.readthedatafromexcel("system",1,6);
		String customername = eu.readthedatafromexcel("system",1,8);
		HomePageSAI hpsai=new HomePageSAI(driver);
		hpsai.getProdmodlink().click();
		ProductDetailPage pdp=new ProductDetailPage(driver);
		pdp.getProductplus().click();
		JavaUtility ju=new JavaUtility();
		long productcode = ju.getrandomphone();
		pdp.getProductcodetxtfld().sendKeys(""+productcode);
		pdp.getProductnametxtfld().sendKeys(productname);
		System.out.println(productdescription);
		Thread.sleep(2000);
		pdp.getProddescriptiontxtfld().sendKeys(productdescription);
		pdp.getProdquantitytxtfld().sendKeys(quantity);
		pdp.getProdonhand().sendKeys(onhand);
		pdp.getPrice().sendKeys(price);
		WebElement prodsubcategory = pdp.getSelectprodcategory();
		WebdriverUtility wdu=new WebdriverUtility();
		wdu.selectbyvisible(prodsubcategory,"Keyboard");
		WebElement supplier = pdp.getSelectprodsupplier();
		wdu.selectby(supplier, "12");
		WebElement date = pdp.getProductdate();
		date.click();
		date.sendKeys(dateofstock);
		pdp.getProdsavebtn().click();
		Thread.sleep(2000);
		pdp.getSearchtxtfld().sendKeys(productname);
		pdp.getDetailaction().click();
		pdp.getEditbtn().click();
		int exptprice = ju.getRandom4DigitNumber();
		 WebElement price2=pdp.getPrice();
		 price2.clear();
		 price2.sendKeys(""+exptprice);
		
		WebElement category = pdp.getCategory();
		wdu.selectbyvisible(category, "Processor");
		hpsai.logoutsai();
		LoginPageSAI lpsai=new LoginPageSAI(driver);
		lpsai.login(un2,pwd2);
		Thread.sleep(3000);
		wdu.alertaccept(driver);
		POSpage pp=new POSpage(driver);
		pp.getProdcategory().click();
		pp.getAddbtn().click();
		WebElement customer = pp.getCustselect();
		wdu.selectbyvisible(customer, customername);
		pp.getSubmitbtn().click();
		pp.getAmttxtfld().sendKeys("5000");
		pp.getPaymentbtn().click();
		Thread.sleep(2000);
		wdu.alertaccept(driver);
		wdu.verifyPage(driver,"login.php");
	}
}
