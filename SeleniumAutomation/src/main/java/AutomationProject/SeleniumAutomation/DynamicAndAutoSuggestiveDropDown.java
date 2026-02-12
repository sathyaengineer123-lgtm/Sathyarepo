package AutomationProject.SeleniumAutomation;

import java.nio.channels.SelectableChannel;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DynamicAndAutoSuggestiveDropDown {

	public static void main(String[] args) {
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		 driver.get("https://www.leafground.com/alert.xhtml");
		 driver.findElement(By.xpath("//i[@class=\"pi pi-server layout-menuitem-icon\"]")).click();
		 driver.findElement(By.xpath("//span[text()=\"Dropdown\"]")).click();
		 WebElement w=driver.findElement(By.cssSelector("select[class=\"ui-selectonemenu\"]"));   //static drop down
		 Select s=new Select(w);
		 s.selectByIndex(2);
		 WebElement w1=driver.findElement(By.cssSelector("div[id=\"j_idt87:country\"]"));    //auto suggestive drop down
		 w1.click();
		 List<WebElement> l=driver.findElements(By.xpath("//ul[@id=\"j_idt87:country_items\"]/li"));
		 for(WebElement option:l)
		 {
			 if(option.getText().equals("USA"))
			 {
				 option.click();
				 break;
			 }
		 }
		 driver.findElement(By.cssSelector("div[id=\"j_idt87:city\"]")).click();
		 List<WebElement> c=driver.findElements(By.xpath("//ul[@id=\"j_idt87:city_items\"]/li"));
		 for(WebElement dr:c)
		 {
			 if(dr.getText().contains("Denver"))
			 {
				 dr.click();
			 }
		 }
//		 WebElement text=driver.findElement(By.id("j_idt87:auto-complete_input"));   //directly enter the text in text box
//	     text.sendKeys("Appium"); 
//	     List<WebElement> course=driver.findElements(By.xpath("//span[@id=\"j_idt87:auto-complete_panel\"]//ul//li"));
//	     for(WebElement cou:course)
//	     {
//	    	 
//	    	if(cou.getText().contains("Appium"))
//	    			 {
//	    		      cou.click();
//	    			 }
//	     }
		 WebElement text1=driver.findElement(By.id("j_idt87:auto-complete_input"));   //directly enter the text in text box
	     text1.sendKeys("Selenium"); 
	     List<WebElement> course1=driver.findElements(By.xpath("//span[@id=\"j_idt87:auto-complete_panel\"]//ul//li"));
	     for(WebElement cour:course1)
	     {
	    	 
	    	if(cour.getText().contains("Selenium"))
	    			 {
	    		      cour.click();
	    			 }
	     }
		 
		 WebElement la=driver.findElement(By.id("j_idt87:lang"));
		 la.click();
		 List<WebElement> language=driver.findElements(By.xpath("//ul[@id=\"j_idt87:lang_items\"]/li"));
		 for(WebElement lan:language)
		 {
			 if(lan.getText().contains("Tamil"))
			 {
				 lan.click();
				 break;
			 }
		 }
		 
	}

}
