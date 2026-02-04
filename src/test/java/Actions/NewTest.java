package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewTest {
	 WebDriver driver;
	  @BeforeTest
	  
	  public void beforeexecution() {
		  System.setProperty("webdriver.chrome.driver", "C:\\Users\\Anaksha Subash\\OneDrive\\Desktop\\Automation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		  driver = new ChromeDriver();
		  driver.get("https://webdriveruniversity.com/Actions/index.html");
		  }
	  @Test
	  public void testcase1()
	  {    
		  Actions ac = new Actions(driver);
		  WebElement dragelement = driver.findElement(By.xpath("//*[@id=\"draggable\"]"));
	      WebElement targetelement = driver.findElement(By.xpath("//*[@id=\"droppable\"]"));
	      ac.dragAndDrop(dragelement, targetelement).perform();
  }
	  @Test
	  public void testcase2()
	  {  
		  Actions ac1 = new Actions(driver);
		  WebElement element = driver.findElement(By.xpath("//*[@id=\"double-click\"]"));
	      ac1.doubleClick(element).perform();
	  }
	  @Test
	  public void testcase3()
	  {  
		  WebElement hoverElement1 = driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[1]/button"));
		
		  Actions ac2 = new Actions(driver);
		  ac2.moveToElement(hoverElement1).perform();
		  WebElement appearElement = driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[1]/div/a"));
		  appearElement.click();
		  
		  WebElement hoverElement2 = driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[2]/button"));
		  ac2.moveToElement(hoverElement2).perform();
		  WebElement appearElement1 = driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[2]/div/a"));
		  appearElement1.click();
		       
	  }
	  @Test
	  public void testcase4()
	  {
		  WebElement element = driver.findElement(By.xpath("//*[@id=\"click-box\"]"));
	      Actions ac3 = new Actions(driver);
	      ac3.clickAndHold(element).perform();  
	  }
	  @AfterTest
		 public void afterexecution()
		  {
			  driver.close();
		  }
}
