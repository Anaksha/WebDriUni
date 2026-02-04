package LoginPortal;

import org.openqa.selenium.Alert;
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
		  System.setProperty("webdriver.chrome.driver", "C:\\Users\\Anaksha Subash\\OneDrive\\Desktop\\Automation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		  driver = new ChromeDriver();
		  driver.get("https://webdriveruniversity.com/Login-Portal/index.html");
		  }
	  @Test
	  public void testcase1()
	  {
		  driver.findElement(By.xpath("//*[@id=\"text\"]")).sendKeys("Nichu");
		  driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Nichu2003");
		  driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		  Alert ac = driver.switchTo().alert();
		  ac.accept();		  
  }
	  @AfterTest
	 public void afterexecution()
	  {
		  driver.close();
	  }
}
