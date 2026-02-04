package AppearDisappear;

import java.time.Duration;

import org.openqa.selenium.By;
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
		  driver.get("https://webdriveruniversity.com/Accordion/index.html");
		  }
	  @Test
	  public void testcase1()
	  {
		  WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"manual-testing-accordion\"]"));
		  WebElement ele2 = driver.findElement(By.xpath("//*[@id=\"cucumber-accordion\"]"));
		  WebElement ele3 = driver.findElement(By.xpath("//*[@id=\"automation-accordion\"]"));
		  WebElement ele4 = driver.findElement(By.xpath("//*[@id=\"click-accordion\"]"));
		  
		  ele1.click();
		  ele2.click();
		  ele3.click();
		  ele4.click();
		  
		  WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5000));
		   WebElement txtele1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"manual-testing-description\"]/p")));
		   WebElement txtele2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"cucumber-testing-description\"]/p")));
		   WebElement txtele3 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"automation-testing-description\"]/p")));
		   WebElement txtele4 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"timeout\"]")));
		  
		   //Verify the text  appeared.
		   if(txtele1.isDisplayed())
		   {
			   System.out.println("Text appeared in the section!");
		   }
		   else
		   {
			   System.out.println("Text did not appear as expected.");
		   }
		   if(txtele2.isDisplayed())
		   {
			   System.out.println("Text appeared in the section!");
		   }
		   else
		   {
			   System.out.println("Text did not appear as expected.");
		   }
		   if(txtele3.isDisplayed())
		   {
			   System.out.println("Text appeared in the section!");
		   }
		   else
		   {
			   System.out.println("Text did not appear as expected.");
		   }
		   if(txtele4.isDisplayed())
		   {
			   System.out.println("Text appeared in the section!");
		   }
		   else
		   {
			   System.out.println("Text did not appear as expected.");
		   }
		 //For making text disappear 
		   ele1.click();
		   ele2.click();
		   ele3.click();
		   ele4.click();
		   
		   
		 //Wait for the text to disappear
	       wait.until(ExpectedConditions.invisibilityOf(txtele1));
	       wait.until(ExpectedConditions.invisibilityOf(txtele2));
	       wait.until(ExpectedConditions.invisibilityOf(txtele3));
	       wait.until(ExpectedConditions.invisibilityOf(txtele4));
	       
	  	  }
	  @AfterTest
	  public void afterexecution()
	  {
		  driver.close();
	  }
		  
  
}
