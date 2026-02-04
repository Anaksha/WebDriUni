package ToDoList;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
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
		  driver.get("https://webdriveruniversity.com/To-Do-List/index.html");
		  }
	  @Test
	  public void testcase1()
	  {
		 WebElement inputField = driver.findElement(By.xpath("//*[@id=\"container\"]/input"));
		 inputField.sendKeys("Wish List");
		 inputField.sendKeys(Keys.RETURN);
		 driver.findElement(By.xpath("/html/body/div/ul/li[4]/span/i")).click();
	}
	  @AfterTest
		 public void afterexecution()
		  {
			  driver.close();
		  }
	  
}
