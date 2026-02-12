package AutomationProject.SeleniumAutomation;

import java.nio.channels.SelectableChannel;
import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.service.DriverFinder;
import org.openqa.selenium.support.ui.Select;

public class ProctorSample {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		Thread.sleep(1000);
		/*
		 * driver.findElement(By.name("name"));
		 * driver.findElement(By.className("container")).click(); Thread.sleep(1000);
		 * driver.findElement(By.cssSelector("div[class=\"alert alert-danger\"]")).
		 * isDisplayed(); System.out.println(driver.findElement(By.
		 * cssSelector("div[class=\"alert alert-danger\"]")).getText());
		 */
		driver.findElement(By.name("name")).sendKeys("sathya");
		driver.findElement(By.name("email")).sendKeys("sathya@gmail.com");
		driver.findElement(By.id("exampleInputPassword1")).sendKeys("sathya");
		driver.findElement(By.id("exampleCheck1")).click();
		WebElement w = driver.findElement(By.id("exampleFormControlSelect1"));
		if (w.isDisplayed()) {
			if (!w.isSelected()) {
				Select s = new Select(w);
				s.selectByIndex(1);
				System.out.println(s.getFirstSelectedOption().getText());
				s.selectByVisibleText("Male");
				System.out.println(s.getFirstSelectedOption().getText());
			}
		}
		driver.findElement(By.id("inlineRadio1")).click();
		driver.findElement(By.cssSelector("input[type=\"date\"]")).sendKeys("25-11-2025");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input[type=\"submit\"]")).click();
		WebElement e = driver.findElement(By.xpath("//div[@class=\"alert alert-success alert-dismissible\"]"));
		if (e.isDisplayed()) {
			String st = e.getText();
			System.out.println(st);
		}
		driver.findElement(By.cssSelector("a[class=\"close\"]")).click();
	}
}
