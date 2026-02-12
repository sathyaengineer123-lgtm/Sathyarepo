package testngAssertion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class hardAssertFacebook 
{
 @Test
 public void f1()
 {
	 WebDriver driver=new ChromeDriver();
	 driver.get("https://www.facebook.com/");
	 WebElement f=driver.findElement(By.linkText("Forgotten password?"));
	 Assert.assertTrue(f.isDisplayed());
 }
}
