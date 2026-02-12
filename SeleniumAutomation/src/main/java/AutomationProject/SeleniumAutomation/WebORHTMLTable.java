package AutomationProject.SeleniumAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebORHTMLTable {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10));
		 driver.get("https://www.w3schools.com/html/default.asp");
		 driver.findElement(By.xpath("//a[text()=\"HTML Tables\"]")).click();
		 System.out.println(driver.findElement(By.xpath("//table[@id=\"customers\"]/tbody/tr[5]/td[2]")).getText());
		 
		 
	}

}
