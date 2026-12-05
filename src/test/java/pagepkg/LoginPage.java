package pagepkg;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginPage {

	WebDriver driver;
	@FindBy(name = "user-name")
	WebElement uname;
	@FindBy(name = "password")
	WebElement pwd;
	@FindBy(name = "login-button")
	WebElement loginbtn;
	
	
	public LoginPage(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	public void titlVerify() {
		String exptitle = "Swag Labs";
		String acttitle = driver.getTitle();
		Assert.assertEquals(exptitle, acttitle);
		System.out.println("title verified");
	}
	
	public void urlcheck() {
		String expurl = "https://www.saucedemo.com/inventory.html";
		String acturl = driver.getCurrentUrl();
		Assert.assertEquals(expurl, acturl);
		System.out.println("url verified");
	}
	
	public void setValues(String username , String password){
		uname.sendKeys(username);
		pwd.sendKeys(password);
		
	}
	
	public void login() {
		loginbtn.click();
	}
	

	
	
	
	
	
	
	
	
	
}
