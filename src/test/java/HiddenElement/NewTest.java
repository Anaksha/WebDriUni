package HiddenElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewTest {
	 WebDriver driver;
	  @BeforeTest
	  
	  public void beforeexecution() {
		  System.setProperty("webdriver.chrome.driver", "C:\\Users\\Anaksha Subash\\OneDrive\\Desktop\\Automation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		  driver = new ChromeDriver();
		  driver.get("https://webdriveruniversity.com/Hidden-Elements/index.html");
		  }
	  @Test
	  public void testcase1()
	  {    
		  Actions ac = new Actions(driver);
		  WebElement ele = driver.findElement(By.xpath("/html/body/div/div[2]/div/div/div[3]/div/div/span"));
		  ac.doubleClick(ele).build().perform();
  }
	  public void afterexecution()
	  {
		  driver.close();
	  }
}
