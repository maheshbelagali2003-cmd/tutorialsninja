package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends Basepage {

	public HomePage(WebDriver driver) {
		super(driver);
		
	}
	//Locators
	By myaccount=By.xpath("//span[@class='caret']");
    By login = By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']");
    By ragistor=By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Register']");
    public void myaccount() {
		driver.findElement(myaccount).click();
	}
public void login() throws InterruptedException {
		driver.findElement(login).click();
		Thread.sleep(5000);
	}
public void registor() {
	driver.findElement(ragistor).click();
}
    
    
    
    
}
