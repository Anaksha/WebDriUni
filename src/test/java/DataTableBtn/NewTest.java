package DataTableBtn;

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
		  driver.get("https://webdriveruniversity.com/Data-Table/index.html");
		  }
	  @Test
	  public void testcase1()
	  {  
		    driver.findElement(By.xpath("//*[@id=\"form-textfield\"]/input[1]")).sendKeys("Nichu");
			driver.findElement(By.xpath("//*[@id=\"form-textfield\"]/input[2]")).sendKeys("Bhai");
			driver.findElement(By.xpath("//*[@id=\"form-textfield\"]/textarea")).sendKeys("Hai I am 22 years old.");
  }
	  @AfterTest
	  public void afterexecution()
	  {
		  driver.close();
	  }
}
