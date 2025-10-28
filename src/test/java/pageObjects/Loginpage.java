package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage extends Basepage {
	
	public Loginpage (WebDriver driver){
		 super(driver);

		 
			}
			//Locators
			 By user=By.xpath("//input[@id='input-email']");
			 By pass=By.xpath("//input[@id='input-password']");
			 By loginbutton=By.xpath("//input[@type='submit']");
			 
			
			public	void username(String us) {
				driver.findElement(user).sendKeys(us);
			}
			public void password(String pa) throws InterruptedException {
				driver.findElement(pass).sendKeys(pa);
				Thread.sleep(5000);
			}
			public	void loginbutton() throws InterruptedException {
				driver.findElement(loginbutton).click();
				Thread.sleep(5000);
			}
			
			public void Teardown() {
				 driver.quit();
			 }
		}

	
