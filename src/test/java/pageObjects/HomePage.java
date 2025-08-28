package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
		}
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement lnkMyAccount;
	
	@FindBy(xpath="//li//a[normalize-space()='Register']")
	WebElement lnkRegister;
	@FindBy(xpath="//li//a[text()='Login']")
	WebElement lnkLogin;
	 // This appears only when logged in (dropdown)
    @FindBy(xpath = "//a[normalize-space()='Logout']")
    WebElement lnkLogoutFromMenu;

    // Logo to go back home (handy fallback)
    @FindBy(xpath = "//div[@id='logo']//a")
    WebElement lnkLogoHome;

    @FindBy(xpath = "//a[normalize-space()='Continue']")
    WebElement btnContinue;
		
	public void clickMyAccount() {
		lnkMyAccount.click();
		
	}
	public void clickRegister() {
		lnkRegister.click();
	
	}
	public void clickLogin() {
		lnkLogin.click();
			}
	public void logoutToHome() {
		lnkLogoutFromMenu.click();
		btnContinue.click();
		
	}

}
