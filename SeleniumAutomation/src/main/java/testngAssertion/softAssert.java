package testngAssertion;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.Assert;
	import org.testng.annotations.Test;
    import org.testng.asserts.SoftAssert;
	public class softAssert {
	    @Test
		public void t2()
		{
			WebDriver driver= new ChromeDriver();
			driver.get("https://www.google.com/");
			SoftAssert s=new SoftAssert();
			s.assertEquals(driver.getTitle(), "Googleee");
			s.assertNotEquals(driver.getTitle(), "Googleee");
			WebElement e=driver.findElement(By.linkText("Gmail"));
			s.assertTrue(e.isDisplayed());
		    s.assertFalse(e.isSelected());
			driver.quit();
			s.assertAll();
		}

	}

	
