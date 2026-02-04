package ButtonClick;



import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Test2 {
	 WebDriver driver;
	  @BeforeTest
	  
	  public void beforeexecution() {
		  System.setProperty("webdriver.chrome.driver", "C:\\Users\\Anaksha Subash\\OneDrive\\Desktop\\Automation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		  driver = new ChromeDriver();
		  driver.get("https://webdriveruniversity.com/Click-Buttons/index.html");
		  }
	  @Test
	  public void testcase1()
	  {
		  WebElement btn = driver.findElement(By.xpath("//*[@id=\"button2\"]"));
		  JavascriptExecutor js = (JavascriptExecutor) driver;
		  js.executeScript("arguments[0].click()", btn);
	  }
	  @AfterTest
	  public void afterexecution()
	  {
		  driver.close();
	  }
	  
}
