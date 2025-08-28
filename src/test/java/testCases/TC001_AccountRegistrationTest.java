package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;


public class TC001_AccountRegistrationTest extends BaseClass {
	
	
	
	
	
	@Test(groups={"Regression","Master"})
	public void verfiy_account_registration(){
		logger.info("***Starting Testcase****");
		
		
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on Registration link");
		hp.clickRegister();
		
		RegistrationPage rp =new RegistrationPage(driver);
		rp.setFirstName(randomeString().toUpperCase());
		rp.setLastName(randomeString().toUpperCase());
		rp.setEmail(randomeString() +"@gmail.com");
		rp.setTelephone(randomeNumber());
		
		
		
		String randompassword = randomeAlphaNumeric();
		rp.setPassword(randompassword);
		rp.setConfirmPass(randompassword);
		
		rp.setPrivacyPolicy();
		rp.setContinue();
		logger.info("Validating excpeted meaasge");
		String confmsg= rp.getConfirmationMsg();
		if(confmsg.equals("Your Account Has Been Created!")) {
			Assert.assertTrue(true);
		}
		else {
			logger.error("Test failed...");
			logger.debug("Debug logs...");
			Assert.assertTrue(false);
			
		}
		}catch(Exception e) {
			
			Assert.fail();
			
		}
		logger.info("********finished Testcase********");
		
		
	}


}
