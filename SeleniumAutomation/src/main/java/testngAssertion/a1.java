package testngAssertion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class a1 {
	@Test
	public void t1()
	{
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.google.com/");
		Assert.assertEquals(driver.getTitle(), "Googlee");
		 Assert.assertNotEquals(driver.getTitle(), "Googleee");
		 WebElement e=driver.findElement(By.linkText("Gmail"));
		 Assert.assertTrue(e.isDisplayed());
		 Assert.assertFalse(e.isSelected());
		 driver.quit();
	}

}
