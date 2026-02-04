package AutoComplete;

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
		  driver.get("https://webdriveruniversity.com/Autocomplete-TextField/autocomplete-textfield.html");
		  }
	  @Test
	  public void testcase1()
	  {    
		  driver.findElement(By.xpath("//*[@id=\"myInput\"]")).sendKeys("Chicken");
		  driver.findElement(By.xpath("//*[@id=\"submit-button\"]")).click();
  }
	  @AfterTest
		 public void afterexecution()
		  {
			  driver.close();
		  }
}
