package DropCheckRadio;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewTest {
	 WebDriver driver;
	  @BeforeTest
 public void beforeexecution() {
		  System.setProperty("webdriver.chrome.driver", "C:\\Users\\Anaksha Subash\\OneDrive\\Desktop\\Automation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		  driver = new ChromeDriver();
		  driver.get("https://webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
		  }
	  @Test
	  public void testcase1()
	  {
		  WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"dropdowm-menu-1\"]"));
		  Select s = new Select(ele1);
		  s.selectByValue("java");
		  WebElement ele2 = driver.findElement(By.xpath("//*[@id=\"dropdowm-menu-2\"]"));
		  Select s1 = new Select(ele2);
		  s1.selectByValue("eclipse");
		  WebElement ele3 = driver.findElement(By.xpath("//*[@id=\"dropdowm-menu-3\"]"));
		  Select s2 = new Select(ele3);
		  s2.selectByValue("javascript");
	}
	  @Test
	  public void testcase2()
	  {   
		  Actions ac = new Actions(driver);
		  WebElement box1 = driver.findElement(By.xpath("//*[@id=\"checkboxes\"]/label[1]/input"));
		  ac.click(box1).build().perform();
		  WebElement box2 = driver.findElement(By.xpath("//*[@id=\"checkboxes\"]/label[2]/input"));
		  ac.click(box2).build().perform();
		  WebElement box3 = driver.findElement(By.xpath("//*[@id=\"checkboxes\"]/label[3]/input"));
		  ac.click(box3).build().perform();
		  WebElement box4 = driver.findElement(By.xpath("//*[@id=\"checkboxes\"]/label[4]/input"));
		  ac.click(box4).build().perform();
	  }
	  @Test
	  public void testcase3()
	  {
		  driver.findElement(By.xpath("//*[@id=\"radio-buttons\"]/input[2]")).click();
	  }
	  @Test
	  public void testcase4()
	  {
		  driver.findElement(By.xpath("//*[@id=\"radio-buttons-selected-disabled\"]/input[3]")).click();
		  WebElement ele = driver.findElement(By.xpath("//*[@id=\"fruit-selects\"]"));
		  Select s3 = new Select(ele);
		  s3.selectByValue("pear");
	  }
	  /*@AfterTest
	  public void afterexecution()
	  {
		  driver.close();
	  }
	  */
		  
	
	  
}
