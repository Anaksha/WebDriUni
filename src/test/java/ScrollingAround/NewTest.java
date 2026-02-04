package ScrollingAround;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewTest {
	 WebDriver driver;
	  @BeforeTest
	  
	  public void beforeexecution() {
		  System.setProperty("webdriver.chrome.driver", "C:\\Users\\Anaksha Subash\\OneDrive\\Desktop\\Automation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		  driver = new ChromeDriver();
		  driver.get("https://webdriveruniversity.com/Scrolling/index.html");
		  }
	  @Test
	  public void testcase1()
	  { 
	   JavascriptExecutor js = (JavascriptExecutor)driver;
	   WebElement ele = driver.findElement(By.xpath("//*[@id=\"zone4\"]"));
	   js.executeScript("arguments[0].scrollIntoView(true);",ele);
	   
	  }
  
}
