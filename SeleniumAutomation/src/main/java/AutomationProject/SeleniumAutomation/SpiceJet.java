package AutomationProject.SeleniumAutomation;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SpiceJet {

	public static void main(String[] args) throws InterruptedException {
    WebDriver driver=new ChromeDriver();
    driver.manage().window().maximize();
   // driver.get("https://rahulshettyacademy.com/AutomationPractice/");
//    Thread.sleep(1000);
//    driver.findElement(By.className("r-1862ga2 r-1loqt21 r-1i10wst r-tceitz r-u8s1d css-76zvg2")).click();
//    driver.findElement(By.className("css-76zvg2 r-cqee49 r-ubezar r-1ozqkpa")).click();
//	  driver.findElement(By.linkText("Abu Dhabi International Airport")).click();
//     driver.findElement(By.id("checkBoxOption1")).click();
//     System.out.println(driver.findElement(By.id("checkBoxOption1")).isSelected());
//     driver.findElement(By.id("checkBoxOption1")).click();
//     System.out.println(driver.findElement(By.id("checkBoxOption1")).isSelected());
//     System.out.println(driver.findElements(By.cssSelector("input[type=\"checkbox\"]")).size());
    driver.get("https://www.spicejet.com/");  
    driver.findElement(By.xpath("input[value=\"Delhi (DEL)\"]")).click();
    driver.findElement(By.xpath("//div[text()=\"Agartala\"]")).click();
    Thread.sleep(2000);
    
    }
      

      
	}


