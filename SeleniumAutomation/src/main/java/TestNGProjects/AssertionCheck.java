package TestNGProjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class AssertionCheck {

	public static void main(String[] args) {
		{
			 WebDriver driver=new ChromeDriver();
			 driver.manage().window().maximize();
			 driver.get("https://www.leafground.com/alert.xhtml");
			 String expected="https://www.leafgtround.com/alert.xhtml";
			 String actual=driver.getCurrentUrl();
//			 Assert.assertEquals(actual, expected);  // Hard assert
//			 System.out.println("welcome");
			 SoftAssert s=new SoftAssert();         // Soft assert
			 s.assertEquals(actual, expected);
//			 s.assertAll();
			 System.out.println("welcome");
             driver.quit();
	}

}}
