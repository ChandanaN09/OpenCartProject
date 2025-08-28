package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {

	public MyAccountPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//h2[text()='My Account']")
	WebElement msgHeading;
	
	
	  // Right-side list-group Logout (when on My Account page)
    @FindBy(xpath = "//a[@class='list-group-item' and normalize-space()='Logout']")
    WebElement lnkLogoutSide;

    // “Account Logout” page → Continue
    @FindBy(xpath = "//a[normalize-space()='Continue']")
    WebElement btnContinue;

   

		
	
	public boolean isMyAccountPageExists() {
		try {
		return (msgHeading.isDisplayed());
	}
		catch(Exception e){
		 return false;
	}
	}
	public void logoutToHome(){
		lnkLogoutSide.click();
		btnContinue.click();
	}
	

}
