package testCases;


import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.Ragistorpage;

public class TC_001_ragistor extends BaseClass {
	
 @Test
  public void actualtest() throws InterruptedException {
	 logger.info("***** Starting TC_001_registor  ****");
	 HomePage hp= new HomePage(driver);
	 hp.myaccount();
	 hp.registor();
	 Ragistorpage rg = new Ragistorpage(driver);
	 	 logger.info("***** Entering all the data  ****");
	 rg.firstname(randomeString().toUpperCase());
	 rg.lastname(randomeString().toUpperCase());
	 rg.Email(randomeString()+"@gmail.com");
	 rg.Telephone(randomeNumber());
	String password = randomAlphaNumeric();
	 rg.password(password);
	 rg.confirmpassword(password);
	 rg.Newsletter();
	 rg.checkbox();
	 rg.continuebutton();
	 Thread.sleep(5000);
	 logger.info("***** Closing TC_001_registor  ****");
 } 
}
