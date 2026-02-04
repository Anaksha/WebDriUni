package ContactUs;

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
	  driver.get("https://webdriveruniversity.com/Contact-Us/contactus.html");
	  }
  @Test
  public void testcase1()
  {
	  driver.findElement(By.xpath("//*[@id=\"contact_form\"]/input[1]")).sendKeys("Nichu");
	  driver.findElement(By.xpath("//*[@id=\"contact_form\"]/input[2]")).sendKeys("Nian");
	  driver.findElement(By.xpath("//*[@id=\"contact_form\"]/input[3]")).sendKeys("nichunian123@gmail.com");
	  driver.findElement(By.xpath("//*[@id=\"contact_form\"]/textarea")).sendKeys("Nothing!");
	  driver.findElement(By.xpath("//*[@id=\"form_buttons\"]/input[2]")).click();
	  driver.findElement(By.xpath("//*[@id=\"form_buttons\"]/input[1]")).click();
	
  }
  @AfterTest
  public void afterexecution()
  {
	  driver.close();
  }
}
