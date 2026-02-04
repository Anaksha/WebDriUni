package PopUpAlert;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewTest {
	 WebDriver driver;
	  @BeforeTest
	  
	  public void beforeexecution() {
		  System.setProperty("webdriver.chrome.driver", "C:\\Users\\Anaksha Subash\\OneDrive\\Desktop\\Automation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		  driver = new ChromeDriver();
		  driver.get("https://webdriveruniversity.com/Popup-Alerts/index.html");
		  }
	  @Test
	  public void testcase1()
	  { 
		  WebElement Btn =driver.findElement(By.xpath("//*[@id=\"button1\"]"));
		  Btn.click();
		  Alert a = driver.switchTo().alert();
		  String txtmsg = driver.switchTo().alert().getText();
		  System.out.println(txtmsg);
		  a.accept();
  }
	  @Test
	  public void testcase2()
	  { 
	  driver.findElement(By.xpath("//*[@id=\"button2\"]")).click();
	  
	  }
	  @Test
	  public void testcase3()
	  {     
		    driver.findElement(By.xpath("//*[@id=\"button3\"]/p/a")).click();
		    By ajaxLoader = By.id("loader");
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
			wait.until(ExpectedConditions.invisibilityOfElementLocated(ajaxLoader));
			WebElement btn = driver.findElement(By.xpath("//*[@id=\"button1\"]/p"));
			btn.click();
			WebElement btnClick = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"button1\"]/p")));
			System.out.println("After clicking, text: " + btnClick.getText());
	}
	  @Test
	  public void testcase4()
	  {
		    WebElement element = driver.findElement(By.xpath("//*[@id=\"button4\"]"));
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("arguments[0].click();",element);
	  }

	  @AfterTest
	 public void afterexecution()
	  {
		  driver.close();
	  }
	  
}
