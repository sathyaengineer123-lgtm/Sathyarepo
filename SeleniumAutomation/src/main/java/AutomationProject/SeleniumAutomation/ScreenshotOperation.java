package AutomationProject.SeleniumAutomation;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Sleeper;

public class ScreenshotOperation {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com");
		TakesScreenshot s=(TakesScreenshot)driver;
		File src=s.getScreenshotAs(OutputType.FILE);
		/*File dest=new File("C:\\Users\\SathyaRavi\\Manual Testing notes\\Docs\\home.png");
		FileUtils.copyFile(src,dest);
		Thread.sleep(1000);
        driver.findElement(By.xpath("//a[text()=\"Contact\"]")).click();
		File dest1=new File("C:\\Users\\SathyaRavi\\Manual Testing notes\\contact.pdf"); //file can't open
		FileUtils.copyFile(src,dest1);
		Thread.sleep(1000);
        driver.findElement(By.xpath("//a[text()=\"Practice\"]")).click();
		File dest2=new File("C:\\Users\\SathyaRavi\\practice.xlsx");  //file can't open
		FileUtils.copyFile(src,dest2);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()=\"Blog\"]")).click();
		File dest3=new File("D:\\blog.csv");      //file can't open
		FileUtils.copyFile(src,dest3);
		Thread.sleep(1000);*/
		driver.findElement(By.xpath("//a[text()=\"Courses\"]")).click();
		File dest4=new File("D:\\Selenium\\Courses.docx");  //file can't open
		FileUtils.copyFile(src,dest4);
		Thread.sleep(1000);
		driver.findElement(By.partialLinkText("Selenium Automation Testing with Java")).click();
		File dest5=new File("C:\\Users\\SathyaRavi\\Manual Testing notes\\Docs\\selenium.jpeg");
		FileUtils.copyFile(src,dest5);
		Thread.sleep(1000);
		Set<String>t=driver.getWindowHandles();
		Iterator<String> i=t.iterator();
		String parent=i.next();
		String child=i.next();
		driver.switchTo().window(child);
		driver.switchTo().window(parent);
		System.out.println("Screenshot saved successfully");
		Thread.sleep(1000);
		driver.quit();
	}

}
