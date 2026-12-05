package pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CartPage {
	WebDriver driver;
	
	
	@FindBy(name = "checkout")
	WebElement checkoutbtn;
	
	
	
	public CartPage(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void cartPageloaded() {
		String exptxt = "Your Cart";
		String acttxt = driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/span")).getText();
		Assert.assertEquals(exptxt, acttxt);
		System.out.println("cart page loaded successfully");
		}
	public void checkoutPress() {
		checkoutbtn.click();
	}
	

}
