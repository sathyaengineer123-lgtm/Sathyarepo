package TestNGProjects;

import java.nio.channels.SelectableChannel;
import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WebForn 
{  
	WebDriver driver;
	@BeforeTest
	void BrowserLaunch()
	{
    System.out.println("SathyaRavi");
    driver= new ChromeDriver();
    driver.manage().window().maximize();
	driver.get("https://formy-project.herokuapp.com/form");
	}
	@BeforeMethod
	void waitComments()
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	}
	@Test(priority=0)
	void firstName()
	{
	WebElement s=driver.findElement(By.id("first-name"));
	s.sendKeys("Sathya");
	}
	@Test(priority = 1)
	void lastName()
	{
		driver.findElement(By.id("last-name")).sendKeys("Ravi");	
	}
	@Test(priority = 3)
	void jobTitle()
	{
		driver.findElement(By.id("job-title")).sendKeys("Ravi");	
	}
	@Test(priority = 2)
	void education()
	{
		driver.findElement(By.id("radio-button-2")).click();	
	}
	@Test(priority = 3)
	void sex()
	{
		driver.findElement(By.id("checkbox-2")).click();	
	}
	@Test(priority = 4)
	void experience()
	{
		WebElement w=driver.findElement(By.id("select-menu"));
		Select s=new Select(w);
		s.selectByIndex(2);	
	}
	@Test(priority = 5)
	void date()
	{
		WebElement w=driver.findElement(By.id("datepicker"));
		w.sendKeys("12/08/2025");
	}
	
	@AfterMethod
	void lastOne() throws InterruptedException
	{
		Thread.sleep(1000);
	}
	@AfterTest
	void broswerClose()
	{
		driver.close();
	}
}
