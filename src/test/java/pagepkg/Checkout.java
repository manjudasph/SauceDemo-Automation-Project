package pagepkg;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Checkout {
WebDriver driver;
	
	
	@FindBy(id = "first-name")
	WebElement firstname;
	
	@FindBy(id = "last-name")
	WebElement lastname;
	
	@FindBy(id = "postal-code")
	WebElement pin;
	
	@FindBy(id = "continue")
	WebElement continuebtn;
	
	@FindBy(id = "finish")
	WebElement finishbtn;
	
	public Checkout(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public void checkoutPageloaded() {
		String exptxt = "Checkout: Your Information";
		String acttxt = driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/span")).getText();
		Assert.assertEquals(exptxt, acttxt);
		System.out.println("checkout page loaded successfully");
		}
	
	public void setaddressValues(String fname, String lname, String pincode) {
		firstname.sendKeys(fname);
		lastname.sendKeys(lname);
		pin.sendKeys(pincode);
	}
	public void continuePress() {
		continuebtn.click();
		
	}
	public void finishPress() {
		Actions a = new Actions(driver);
		a.scrollByAmount(0, 500).perform();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		finishbtn.click();
		
	}
}
