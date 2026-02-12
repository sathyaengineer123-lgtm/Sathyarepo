package testngAnnotations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(testngListeners.l1.class)
public class a1 {
	WebDriver driver;
	@BeforeTest
	public void bt()
	{
	driver=new ChromeDriver();
	driver.get("https://www.google.com/");
	}
	@BeforeClass
	public void bc()
	{
		driver.manage().window().maximize();
	}
	@BeforeMethod
	public void bm()
	{
		driver.navigate().refresh();
	}
	@Test
	public void t1()
	{
		System.out.println(driver.getTitle());
	}
	@Test
	public void t2()
	{
		driver.findElement(By.linkText("Images")).click();
	}
	@AfterMethod()
	public void am()
	{
		driver.manage().deleteAllCookies();
	}
	@AfterClass
	public void ac()
	{
		System.out.println(driver.getCurrentUrl());
	}
	@AfterTest
	public void at()
	{
		driver.quit();
	}	
}
