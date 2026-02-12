package AutomationProject.SeleniumAutomation;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertTypes 
{
public static void main(String[] args) throws InterruptedException 
{
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.leafground.com/alert.xhtml");
		 WebElement alt=driver.findElement(By.id("j_idt88:j_idt91"));
		 alt.click();
         Alert al=driver.switchTo().alert();
         Thread.sleep(1000);
         System.out.println(al.getText());
         al.accept();
         System.out.println(driver.findElement(By.id("simple_result")).getText());
         WebElement c=driver.findElement(By.id("j_idt88:j_idt93"));
         c.click();
         System.out.println(al.getText());
//       al.accept();
//       System.out.println(driver.findElement(By.id("result")).getText());
         al.dismiss();
         System.out.println(driver.findElement(By.xpath("//span[contains(text(),'User Clicked')]")).getText());
         WebElement st=driver.findElement(By.id("j_idt88:j_idt95"));
         st.click();
         System.out.println(driver.findElement(By.xpath("//p[contains(text(),\"You have clicked\")]")).getText());
         driver.findElement(By.xpath("//div[@id='j_idt88:j_idt96']//span[@class='ui-icon ui-icon-closethick']")).click();
 //      driver.findElement(By.xpath("//div[@class=\"ui-dialog-footer ui-widget-content\"]//span[@class=\"ui-button-text ui-c\"]")).click();
         WebElement m=driver.findElement(By.id("j_idt88:j_idt100"));
         m.click();
         Thread.sleep(2000);
         System.out.println(driver.findElement(By.xpath("//p[contains(text(),\"Unless you close this\")]")).getText());
         driver.findElement(By.xpath("//div[@id='j_idt88:j_idt101']//a[@aria-label='Close']")).click();
         WebElement cnf=driver.findElement(By.id("j_idt88:j_idt104"));
         cnf.click();
         Thread.sleep(2000);
         System.out.println(al.getText());
//       al.accept();
//       System.out.println(driver.findElement(By.id("confirm_result")).getText());
//       al.dismiss();
//       System.out.println(driver.findElement(By.xpath("//span[contains(text(),\"User cancelled the prompt\")]")).getText());
         al.sendKeys("If you have questions, suggestions, or business proposals, fill up the form below and I’ll be in touch as soon as I get it!\r\n"+ "\r\n"+ "If you have questions, suggestions, or business proposals, fill up the form below and I’ll be in touch as soon as I get it!");
         al.accept();
         Thread.sleep(2000);
         System.out.println(driver.findElement(By.id("confirm_result")).getText());
         Thread.sleep(2000);
         driver.findElement(By.id("j_idt88:j_idt106")).click();
         System.out.println(driver.findElement(By.id("j_idt88:j_idt107_title")).getText());
         System.out.println(driver.findElement(By.cssSelector(".ui-confirm-dialog-message")).getText());
//       driver.findElement(By.id("j_idt88:j_idt108")).click();
//       driver.findElement(By.id("j_idt88:j_idt109")).click(); 
         driver.findElement(By.xpath("//div[@id=\"j_idt88:j_idt107\"]//span[@class=\"ui-icon ui-icon-closethick\"]")).click();
         driver.findElement(By.id("j_idt88:j_idt111")).click();
         driver.findElement(By.xpath("//p[contains(text(),\"I am Sweet Alert\")]")).getText();
         driver.findElement(By.cssSelector("span[class=\"ui-icon ui-icon-minus\"]")).click();
         Thread.sleep(1000);
         driver.findElement(By.cssSelector("span[class=\"ui-icon ui-icon-plus\"]")).click();
         Thread.sleep(1000);
         driver.findElement(By.cssSelector("span[class=\"ui-icon ui-icon-extlink\"]")).click();
         Thread.sleep(1000);
         driver.findElement(By.xpath("//div[@id=\"j_idt88:j_idt112\"]//a[@class=\"ui-dialog-titlebar-icon ui-dialog-titlebar-close ui-corner-all\"]")).click();
         Thread.sleep(2000);
	     System.out.println("Program executed successfully");
         driver.close();	 
	}

}
