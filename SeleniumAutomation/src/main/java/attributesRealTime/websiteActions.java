package attributesRealTime;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class websiteActions {
	WebDriver driver;
		@Test(priority=0, description="visiting website", groups="L")
		public void visiting()
		{
			driver= new ChromeDriver();
			driver.get("http://www.google.com");//1
		}
		
		@Test(priority=1, description="maximising", groups="L")
		public void maximising()
		{
			driver.manage().window().maximize();
		}
		
		@Test(priority=2, description="refreshing", invocationCount=3, groups="L")
		public void refreshing()
		{
			driver.navigate().refresh();
		}
		
		@Test(priority=3, description="clicking", dependsOnGroups="L")
		public void clicking()
		{
			driver.findElement(By.linkText("Images")).click();
		}
		
		@Test(priority=4, description="closing", dependsOnGroups="L", timeOut=3000)
		public void closing()
		{
			driver.quit();
		}
	}
	


