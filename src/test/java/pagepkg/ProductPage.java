package pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ProductPage {
	WebDriver driver;
	
	@FindBy(id="add-to-cart-sauce-labs-backpack")
	WebElement addtocartbtn;
	@FindBy(xpath = "//*[@id=\"shopping_cart_container\"]/a/span")
	WebElement carticon;
	
	@FindBy(name = "checkout")
	WebElement checkoutbtn;
	
	
	
	public ProductPage(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public void productPageloaded() {
		String exptxt = "Products";
		String acttxt = driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/span")).getText();
		Assert.assertEquals(exptxt, acttxt);
		System.out.println("product page loaded successfully");
		
	}
	public void addProducts() {
		addtocartbtn.click();
	}
	public void carticonclick() {
		carticon.click();
	}
//	public void cartPageloaded() {
//		String expcarttxt = "Your Cart";
//		String actcarttxt = driver.findElement(By.xpath("/html/body/div/div/div/header/div[2]/span")).getText();
//		Assert.assertEquals(expcarttxt, actcarttxt);
//		System.out.println("cart page loaded successfully");
//		}
	public void checkoutPress() {
		checkoutbtn.click();
	}
	
}
