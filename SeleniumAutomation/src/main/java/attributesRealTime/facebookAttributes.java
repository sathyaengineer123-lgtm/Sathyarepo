package attributesRealTime;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class facebookAttributes {
	WebDriver driver;
	@Test(priority=0, description="visiting facebook", groups="f")
	public void visiting()
	{
		driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");//1
	}
	@Test(priority=1, description="maximizing", groups="f")
	public void maximizing()
	{
		driver.manage().window().maximize();
	}
	@Test(priority=2, description="username",dependsOnGroups ="f")
	public void user()
	{
		driver.findElement(By.id("email")).sendKeys("hi");
	}
	@Test(priority=3, description="password",dependsOnGroups ="f")
	public void pswd()
	{
		driver.findElement(By.id("pass")).sendKeys("hello");
	}
	@Test(priority=4, description="closing",dependsOnGroups ="f")
	public void close()
	{
		driver.quit();
	}
}
