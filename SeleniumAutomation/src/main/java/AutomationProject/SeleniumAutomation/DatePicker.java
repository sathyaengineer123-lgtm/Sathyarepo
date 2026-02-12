package AutomationProject.SeleniumAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10));
		 driver.get("https://formy-project.herokuapp.com/datepicker");
		 driver.findElement(By.id("datepicker")).click();
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("//table[@class=\"table-condensed\"]/tbody/tr[5]/td[6]")).click();

	}

}
