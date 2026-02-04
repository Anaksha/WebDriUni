package DatePicker;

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
		  driver.get("https://webdriveruniversity.com/Datepicker/index.html");
		  }
	  @Test
	  public void testcase1() throws InterruptedException
	  {
		  String month = "January 2025";
			WebElement datepickerInput = driver.findElement(By.xpath("//*[@id=\"datepicker\"]/input"));
			datepickerInput.click();
			Thread.sleep(2000);
			while(true)
				{
				 String monthyrTxt = driver.findElement(By.xpath("/html/body/div[2]/div[1]/table/thead/tr[1]/th[2]")).getText();
				 
				 if(monthyrTxt.equals(month))
				 {
					break;
				 }
				 else
				 {
					 WebElement leftArrow = driver.findElement(By.xpath("/html/body/div[2]/div[1]/table/thead/tr[1]/th[1]"));
					 leftArrow.click();
				 }
				}
			WebElement day = driver.findElement(By.xpath("/html/body/div[2]/div[1]/table/tbody/tr[4]/td[7]"));
			day.click();
  }
	  @AfterTest
	  public void afterexecution()
	  {
		  driver.close();
	  }
}
