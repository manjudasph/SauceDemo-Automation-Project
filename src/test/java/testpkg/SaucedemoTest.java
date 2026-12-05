package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.CartPage;
import pagepkg.Checkout;
import pagepkg.LoginPage;
import pagepkg.ProductPage;

public class SaucedemoTest  extends BaseClass {
	
	@Test 
	public void logintest() throws InterruptedException {
		LoginPage lg = new LoginPage(driver);
		lg.titlVerify();
		lg.setValues("standard_user", "secret_sauce");
		lg.login();
		lg.urlcheck();
		Thread.sleep(2000);
		
		
	}
	@Test(dependsOnMethods = "logintest")
	public void producttest() throws InterruptedException {
		ProductPage pg = new ProductPage(driver);
		pg.productPageloaded();
		pg.addProducts();
		pg.carticonclick();
		//pg.cartPageloaded();
		//pg.checkoutPress();
		Thread.sleep(2000);
		
	}
	@Test(dependsOnMethods = "producttest")
	public void carttest() throws InterruptedException {
		CartPage ct = new CartPage(driver);
		ct.cartPageloaded();
		ct.checkoutPress();	
		Thread.sleep(2000);
	}
	
	@Test(dependsOnMethods = "carttest")
	public void checkoutest() throws InterruptedException {
		Checkout co = new Checkout(driver);
		co.checkoutPageloaded();
		co.setaddressValues("Manjudas", "PH", "679104");
		co.continuePress();
		Thread.sleep(2000);
		co.finishPress();
	}
	
	
	
	
	

}
