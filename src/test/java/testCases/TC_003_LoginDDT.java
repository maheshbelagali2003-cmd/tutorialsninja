package testCases;



import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.Loginpage;
import utilities.DataPoviders;

public class TC_003_LoginDDT extends BaseClass {
 @Test(dataProvider="LoginData", dataProviderClass=DataPoviders.class)	
	public void verify_loginDDT(String email,String password,String exp) throws InterruptedException {
	 //HomePage
	 HomePage hp= new HomePage(driver);
	 hp.myaccount();
	 hp.login();
	 // LoginPage
	Loginpage lp= new Loginpage(driver);
	lp.username(email);
	
	 lp.password(password);
	 Thread.sleep(5000);
    lp.loginbutton();
    Thread.sleep(5000);

 }

 

}
