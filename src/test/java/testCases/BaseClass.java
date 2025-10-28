package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.apache.logging.log4j.LogManager;//log4j
import org.apache.logging.log4j.Logger;   //log4j

public class BaseClass  {
	
	
 public WebDriver driver;
 public Logger logger;

@Parameters({"os", "browser"})
@BeforeClass
  public void oppenapp(String os,String br) throws InterruptedException {
	logger=LogManager.getLogger(this.getClass());//Log4j
	
	switch(br.toLowerCase())
	  {
	  case "chrome": driver=new ChromeDriver(); break;
	  case "edge": driver=new EdgeDriver(); break;
	  case "firefox": driver=new FirefoxDriver(); break;
	  default: System.out.println("No matching browser..");
	     return;
	  }
	 WebDriverManager.chromedriver().setup();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


	 driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
		 driver.manage().window().maximize();
		 Thread.sleep(5000);	 
	}
	@AfterClass
	 public void tearDown() {
		driver.quit();
	}
	public String randomeString()
	 {
	  String generatedString=RandomStringUtils.randomAlphabetic(5);
	  return generatedString;
	 }
	 
	 public String randomeNumber()
	 {
	  String generatedString=RandomStringUtils.randomNumeric(10);
	  return generatedString;
	 }
	 
	 public String randomAlphaNumeric()
	 {
	  String str=RandomStringUtils.randomAlphabetic(3);
	  String num=RandomStringUtils.randomNumeric(3);
	  
	  return (str+"@"+num);
	 }

}
