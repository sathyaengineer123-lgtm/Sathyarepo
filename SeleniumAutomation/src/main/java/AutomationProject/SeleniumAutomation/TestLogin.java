package AutomationProject.SeleniumAutomation;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByClassName;
import org.openqa.selenium.By.ByLinkText;
import org.openqa.selenium.By.ByTagName;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestLogin {

	public static void main(String[] args) throws InterruptedException 
	{
	WebDriver driver=new ChromeDriver();
	driver.get("https://practicetestautomation.com/practice-test-login/");
	driver.manage().window().maximize();
	System.out.println(driver.getTitle());
	driver.findElement(By.id("username")).sendKeys("student");
	driver.findElement(By.name("password")).sendKeys("Password123");
	driver.findElement(By.className("btn")).click();
//	String s=driver.findElement(By.className("post-title")).getText();
//	System.out.println(s);
	System.out.println(driver.findElement(By.tagName("h1")).getText());
	//driver.findElement(By.linkText("Log out")).click();
	driver.findElement(By.partialLinkText("Log")).click();
	driver.findElement(By.className("custom-logo")).click();
	}

}
