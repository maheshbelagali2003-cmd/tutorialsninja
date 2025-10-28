package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Myaccountpage extends Basepage {

	public Myaccountpage (WebDriver driver){
		 super(driver);
}
	
	//Loctors
	By Myaccount =By.xpath(" ");
	
	
	
public void	Myaccount() {
	driver.findElement( Myaccount).click();
}
	
}