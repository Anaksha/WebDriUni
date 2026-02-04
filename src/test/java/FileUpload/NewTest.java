package FileUpload;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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
		  driver.get("https://webdriveruniversity.com/File-Upload/index.html");
		  }
	  @Test
	  public void testcase1()
	  {    
		    WebElement chooseFile = driver.findElement(By.xpath("//*[@id=\"myFile\"]"));
			chooseFile.sendKeys("C:\\Users\\Anaksha Subash\\OneDrive\\Pictures");
			try
			{
				Thread.sleep(5000);
			}
			catch(InterruptedException e)
			{
				e.printStackTrace(); 
			}
	        driver.findElement(By.xpath("//*[@id=\"submit-button\"]")).click();
  }
	  @AfterTest
	  public void afterexecution()
	  {
		  driver.close();
	  }
}
