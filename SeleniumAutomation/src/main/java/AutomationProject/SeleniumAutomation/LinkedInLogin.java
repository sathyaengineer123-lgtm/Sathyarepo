package AutomationProject.SeleniumAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class LinkedInLogin 
{
	public static void main(String[] args) 
	{
    WebDriver driver=new EdgeDriver();
    driver.manage().window().maximize();
    driver.get("https://www.linkedin.com/");
    driver.findElement(By.xpath("//a[contains(text(),\"Sign in with email\")]")).click();
    driver.findElement(By.id("username")).sendKeys("sathyaeswaran118@gmail.com");
    driver.findElement(By.id("password")).sendKeys("Sathya@1007");
    //driver.findElement(By.id("password-visibility-toggle")).click();
    driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
    }

}
