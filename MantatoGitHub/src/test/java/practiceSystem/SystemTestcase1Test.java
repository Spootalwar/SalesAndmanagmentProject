package practiceSystem;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.SAI.webdriverutility.WebdriverUtility;
import com.salesandinventory.baseutility.Baseclass;
import com.salesandinventory.excelutility.ExcelUtility;
import com.salesandinventory.fileutility.FileUtility;
import com.salesandinventory.javautility.JavaUtility;
import com.salesandinventory.objectrepository.HomePageSAI;
import com.salesandinventory.objectrepository.LoginPagePOS;
import com.salesandinventory.objectrepository.LoginPageSAI;
import com.salesandinventory.objectrepository.POSpage;
import com.salesandinventory.objectrepository.ProductDetailPage;
@Listeners(com.SAI.listnerImplimentation.ListenerImplimentaion.class)
public class SystemTestcase1Test extends Baseclass {
	
	@Test
	public void addProducttocart() throws Throwable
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
		HomePageSAI hpsai=new HomePageSAI(driver);
		hpsai.getProdmodlink().click();
		ProductDetailPage pdp=new ProductDetailPage(driver);
		pdp.getProductplus().click();
		JavaUtility ju=new JavaUtility();
		long productcode = ju.getrandomphone();
		pdp.getProductcodetxtfld().sendKeys(""+productcode);
		pdp.getProductnametxtfld().sendKeys(productname);
		Thread.sleep(2000);
		pdp.getProddescriptiontxtfld().sendKeys(productdescription);
		pdp.getProdquantitytxtfld().sendKeys(quantity);
		pdp.getProdonhand().sendKeys(onhand);
		pdp.getPrice().sendKeys(price);
		WebElement prodsubcategory = pdp.getSelectprodcategory();
		WebdriverUtility wdu=new WebdriverUtility();
		wdu.selectbyvisible(prodsubcategory, "Keyboard");
		WebElement supplier = pdp.getSelectprodsupplier();
		wdu.selectby(supplier, "12");
		WebElement date = pdp.getProductdate();
		date.click();
		date.sendKeys(dateofstock);
		pdp.getProdsavebtn().click();
		hpsai.logoutsai();
		Thread.sleep(4000);
		LoginPagePOS lppos=new LoginPagePOS(driver);
		lppos.loginPOS(un2, pwd2);
		wdu.externalwaitAlert(driver);
		wdu.alertaccept(driver);
		POSpage pp=new POSpage(driver);
		pp.getProdcategory().click();
		pp.getAddbtn().click();
		WebElement customer = pp.getCustselect();
		wdu.selectby(customer,"28");
		pp.getProddeletefromcart().click();
		boolean submitbtn = pp.getSubmitbtn().isDisplayed();
		Assert.assertEquals(submitbtn,true);
		
		
		
		
		
		
		
	}

}
