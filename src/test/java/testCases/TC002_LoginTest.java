package testCases;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class TC002_LoginTest extends BaseClass {
 @Test(groups={"Sanity","Master"})
 public void verify_login() {
	 logger.info("*****starting TC002_logintest*****");
	 try{
		 //HomePage
	 
	 HomePage hp=new HomePage(driver); 
	 hp.clickMyAccount();
	 hp.clickLogin();
	 
	 //Login
	 LoginPage lp= new LoginPage(driver);
	 lp.setEmail(p.getProperty("email"));
	 lp.setPassword(p.getProperty("password"));
	 lp.clickLogin();
	 
	 //MyAccount
	 MyAccountPage myacc=new MyAccountPage(driver);
	 boolean targetpage=myacc.isMyAccountPageExists();
	 //Assert.assertEquals(targetpage, true,"login failed");
	 Assert.assertTrue(targetpage);
	
 }
	 catch(Exception e) {
		Assert.fail();
	 }
	 logger.info("*********finished testcase********");
	 }
}
