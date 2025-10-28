package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.Loginpage;
import pageObjects.Myaccountpage;

public class TC_002_logintest extends BaseClass {
	 @Test
	  void actualtest() throws InterruptedException {
		 
	 //Homepage
	 HomePage hp= new HomePage(driver);
	 hp.myaccount();
	 hp.login();
		
		  
		 //Loginpage
	    Loginpage lp = new Loginpage(driver);
		 lp.username(randomeString()+"@gmail.com");
		 String password = randomAlphaNumeric();
		 lp.password(password);
		 Thread.sleep(5000);
	     lp.loginbutton();
	     Thread.sleep(5000);
	 
	     //Myaccountpage
		Myaccountpage mc= new Myaccountpage(driver);
		mc.Myaccount();

	}

}
