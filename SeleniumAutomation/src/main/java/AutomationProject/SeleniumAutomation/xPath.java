package AutomationProject.SeleniumAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xPath 
{
        public static void main(String[] args) 
        {
        	WebDriver driver=new ChromeDriver();
        	driver.get("https://practicetestautomation.com/practice-test-login/");
        	driver.manage().window().maximize();
		    driver.findElement(By.xpath("//input[@id=\"username\"]")).sendKeys("student");
		    driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("Password123");
		    driver.findElement(By.xpath("//button[@id=\"submit\"]")).click();
            System.out.println(driver.findElement(By.xpath("//h1[@class=\"post-title\"]")).getText());
            driver.findElement(By.xpath("//a[text()=\"Log out\"]")).click();
            //driver.findElement(By.xpath("//img[@class=\"custom-logo\"]")).click();
            driver.findElement(By.xpath("//a[text()=\"Home\"]")).click();
            //driver.findElement(By.partialLinkText("nine courses")).click();
            driver.findElement(By.xpath("//a[text()=\"Practice\"]")).click();
            driver.findElement(By.xpath("//a[text()=\"Test Login Page\"]")).click();	
            driver.findElement(By.xpath("//a[text()=\"Contact\"]")).click();
            driver.findElement(By.id("wpforms-161-field_0")).sendKeys("sathya");
            driver.findElement(By.id("wpforms-161-field_0-last")).sendKeys("ravikumar");
            driver.findElement(By.id("wpforms-161-field_1")).sendKeys("sathyaeswaran@gmail.com");
            driver.findElement(By.name("wpforms[fields][2]")).sendKeys("If you have questions, suggestions, or business proposals, fill up the form below and I’ll be in touch as soon as I get it!\r\n");
            /*driver.findElement(By.className("recaptcha-checkbox-border")).click();
            driver.findElement(By.className("rc-button-default goog-inline-block")).click();*/      //we can't automate i'm not robot
            driver.findElement(By.id("wpforms-submit-161")).click();
            
	}
        
        
}
