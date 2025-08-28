package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {

	public RegistrationPage(WebDriver driver) {
		super(driver);
		
	}
	
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement txtFirstname; 
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement txtLastname; 
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txtemail; 
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement txtTelephone; 
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txtPassword; 
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement txtConfirmPass; 
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement chkdPolicy;
	@FindBy(xpath="//input[@value='Continue']")
	WebElement btnContinue;
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgConfirmation; 
	
	public void setFirstName(String fname) {
		txtFirstname.sendKeys(fname);
		}
	public void setLastName(String lname) {
		txtLastname.sendKeys(lname);
		}
	public void setEmail(String email) {
		txtemail.sendKeys(email);
	}
	public void setTelephone(String tel) {
		txtTelephone.sendKeys(tel);
	}
	public void setPassword(String pass) {
		txtPassword.sendKeys(pass);
	}
	public void setConfirmPass(String pass) {
		txtConfirmPass.sendKeys(pass);
		}
	public void setPrivacyPolicy() {
		chkdPolicy.click();
	}public void setContinue() {
		btnContinue.click();
	}
	public String getConfirmationMsg() {
		try {
			return(msgConfirmation.getText());}
		catch(Exception e) {
			return (e.getMessage());
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

}
