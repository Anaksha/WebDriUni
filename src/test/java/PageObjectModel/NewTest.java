package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewTest {
	 WebDriver driver;
	  @BeforeTest
	  
	  public void beforeexecution() {
		  System.setProperty("webdriver.chrome.driver","C:\\Users\\Anaksha Subash\\OneDrive\\Desktop\\Automation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		    driver = new ChromeDriver();
	        driver.get("https://webdriveruniversity.com/IFrame/index.html");
	        driver.manage().window().maximize();
	       
	        
		  }
	  @Test
	  public void testcase1()
	  {
		  driver.switchTo().frame("frame");
	      driver.findElement(By.xpath("//*[@id=\"button-find-out-more\"]/b")).click();
  }

	  @AfterTest
	 public void afterexecution()
	  {
		  driver.close();
	  }
}
