package AutomationProject.SeleniumAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Frames {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
//		 driver.get("https://www.leafground.com/");
//		 driver.findElement(By.cssSelector("i[class=\"pi pi-globe layout-menuitem-icon\"]")).click();
//		 driver.findElement(By.cssSelector("i[class=\"pi pi-fw pi-stop layout-menuitem-icon\"]")).click();
//		 Thread.sleep(1000);
//		 WebElement web=driver.findElement(By.xpath("//iframe[@src='page.xhtml']"));   //normal method
//		 driver.switchTo().frame(web);
//         WebDriverWait w=new WebDriverWait(driver,Duration.ofSeconds(5));     //using explicit wait
//         w.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//iframe[@src='page.xhtml']")));
//		 WebElement w3=driver.findElement(By.xpath("//iframe[@id='frame2']"));
//		 driver.switchTo().frame(w3);
//         w.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//iframe[@id='frame2']")));	
//         driver.findElement(By.xpath("//button")).click();
//         driver.switchTo().defaultContent();         //Come back to main page 
//		 WebElement w4=driver.findElement(By.cssSelector("iframe[src=\"default.xhtml\"]"));
//		 driver.switchTo().frame(w4);
//         w.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.cssSelector("iframe[src=\"default.xhtml\"]")));	
//         driver.findElement(By.xpath("//button[@id='Click']")).click();
//		 WebElement w1=driver.findElement(By.cssSelector("iframe[src=\"nested.xhtml\"]"));  //count frames
//		 driver.switchTo().frame(w1);
//		 driver.findElement(By.xpath("//button[text()=\"Count Frames\"]")).click();
//         Thread.sleep(1000);
//		 driver.close();
		 
		 driver.get("https://the-internet.herokuapp.com/");
		 driver.findElement(By.linkText("Nested Frames")).click();
//		 System.out.println(driver.findElement(By.tagName("frame")).getSize());
		 //WebElement f=driver.findElement(By.cssSelector("frame[src=\"/frame_top\"]"));
		 driver.switchTo().frame("frame-top");
		 //WebElement f1=driver.findElement(By.cssSelector("frame[src=\"/frame_middle\"]"));
		 driver.switchTo().frame("frame-middle");
		 System.out.println(driver.findElement(By.id("content")).getText());
		 
	}

}
