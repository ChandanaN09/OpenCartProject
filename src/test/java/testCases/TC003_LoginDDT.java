package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.DataProviders;

/* data is valid -login sucessfull -testpass -logout
 * data is valid-login failed test fail
 * data is invalid -login sucess -test fail -logout
 * data is invalid -login falied -test pass
 */

@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class,groups="Datadriven")//classanme wherendataproviders is present
//if data provider is in same class after dp="LD" the next things are not required and   LoginData is method name
public class TC003_LoginDDT extends BaseClass{
	public void verify_loginDTT(String email,String password,String exptres) 
	{
		logger.info("*****Starting TC003_LoginData*****");
		
		try {
		 HomePage hp=new HomePage(driver);
		 hp.clickMyAccount();
		 hp.clickLogin();
		 
		 //Login
		 LoginPage lp= new LoginPage(driver);
		 lp.setEmail(email);
		 lp.setPassword(password);
		 lp.clickLogin();
		 
		 //MyAccount
		 MyAccountPage myacc=new MyAccountPage(driver);
		 boolean targetpage=myacc.isMyAccountPageExists();
		 if(exptres.equalsIgnoreCase("valid")) {//if data is valid checking and to ignore the upeer and lowercase used eualsIgnore
			 if(targetpage) {//login is sucessfull or not
				 
				 myacc.logoutToHome();
				 Assert.assertTrue(true);
			 }//if data is valid and login is unsucessful
			 else {
				 Assert.assertTrue(false);//data is valid -login sucessfull -testpass -logout
				                          // data is valid-login failed test fail
			 }
		 }
		 if(exptres.equalsIgnoreCase("invalid")) {//if data is invalid checking and to ignore the upeer and lowercase used eualsIgnore
			 if(targetpage) {
				 myacc.logoutToHome();
				 Assert.assertTrue(false);//data is invalid -login sucess -test fail -logout
				 
			 }
			 else {
				 Assert.assertTrue(true);// data is invalid -login falied -test pass
			 }
				 
			 }
		}catch(Exception e) {
			Assert.fail();
		}
		 logger.info("*****Finished TC003_LoginData*****");
		 
		
	}
	

}
