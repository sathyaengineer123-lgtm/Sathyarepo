package AutomationProject.SeleniumAutomation;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
//		driver.get("https://practicetestautomation.com/courses/");
//		//driver.findElement(By.partialLinkText("Selenium Automation Testing with Java")).click();
//		Thread.sleep(4000);
//		driver.findElement(By.className("ud-text-bold")).click();
//		Set<String>t=driver.getWindowHandles();
//		Iterator<String> i=t.iterator();
//		String parent=i.next();
//		String child=i.next();
//		//String child1=i.next();
//		driver.switchTo().window(child);
//		System.out.println(driver.findElement(By.xpath("//h1[@class=\"ud-heading-xxl clp-lead__title clp-lead__title--small\"]")).getText());
//        //driver.switchTo().window(child1);
//        driver.switchTo().window(parent);
//        driver.quit();
		System.out.println("******");
		driver.get("https://the-internet.herokuapp.com/");
		driver.findElement(By.linkText("Multiple Windows")).click();
		driver.findElement(By.linkText("Click Here")).click();
		Set<String> s=driver.getWindowHandles();
		Iterator<String> i=s.iterator();
		String parent=i.next();
		String child=i.next();
		driver.switchTo().window(child);
		System.out.println(driver.findElement(By.tagName("h3")).getText());
		driver.switchTo().window(parent);
		System.out.println(driver.findElement(By.tagName("h3")).getText());
	}

}
