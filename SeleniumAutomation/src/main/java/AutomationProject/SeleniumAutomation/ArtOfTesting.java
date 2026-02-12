package AutomationProject.SeleniumAutomation;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.service.DriverFinder;
import org.openqa.selenium.support.ui.Select;

import net.bytebuddy.implementation.bytecode.ShiftLeft;

public class ArtOfTesting 
{
	public static void main(String[] args) throws InterruptedException 
	{
		    WebDriver driver=new ChromeDriver();
		    driver.manage().window().maximize();
		    driver.get("https://artoftesting.com/samplesiteforselenium");
		    driver.findElement(By.xpath("//div[@class='inside-navigation grid-container']//a[@aria-label='Open search']")).click();
		    Thread.sleep(1000);
		    driver.findElement(By.className("gp-modal__overlay")).click();
		    driver.findElement(By.xpath("//a[text()=\"ArtOfTesting\"]")).click();
		    driver.navigate().back();
		    Thread.sleep(1000);
		    WebElement text=driver.findElement(By.xpath("//div[@id=\"idOfDiv\"]/p/b"));
		    String t=text.getText();
		    System.out.println(t);
		    
		    WebElement link=driver.findElement(By.partialLinkText("link"));
		    link.click();
		    
		    WebElement textBox=driver.findElement(By.id("fname"));
		    textBox.sendKeys("sathyaravi");
		    textBox.clear();
		    textBox.sendKeys("automation testing");
		    
		    WebElement button=driver.findElement(By.id("idOfButton"));
		    button.click();
		    
		    WebElement radio=driver.findElement(By.xpath("//input[@value=\"female\"]"));
      	    if(radio.isDisplayed())
		    {
		    	if(radio.isEnabled())
		    	{
		    		if(!radio.isSelected())
		    		{
		    			radio.click();
		    		}
		    	}
		    }
      	    
		    WebElement checkBox=driver.findElement(By.className("Automation"));
		    if(checkBox.isDisplayed())
		    {
		    	if(checkBox.isEnabled())
		    	{
		    		if(!checkBox.isSelected())
		    		{
		    			checkBox.click();
		    		}
		    	}
		    }
		    
		    WebElement checkBox1=driver.findElement(By.className("Performance"));
		    if(checkBox1.isDisplayed())
		    {
		    	if(checkBox1.isEnabled())
		    	{
		    		if(!checkBox1.isSelected())
		    		{
		    			checkBox1.click();
		    		}
		    	}
		    }
   
		    WebElement dropDown=driver.findElement(By.id("testingDropdown"));   //Static drop down
		    if(dropDown.isDisplayed())
		    {
		    	if(dropDown.isEnabled())
		    	{
		    			Select option=new Select(dropDown);
		    			option.selectByIndex(3);
		    			Thread.sleep(1000);
		    			option.selectByValue("Performance");
		    			Thread.sleep(1000);
		    			option.selectByVisibleText("Manual Testing");
		    			/*option.deselectByIndex(3);
		    			Thread.sleep(1000);
		    			option.deselectByVisibleText("Manual Testing");
		    			Thread.sleep(1000);
		    			option.deselectByValue("Performance");
		    			option.deselectAll();*/
		    	}
		    	}
		       
		    WebElement doubleclick=driver.findElement(By.id("dblClkBtn"));
		    Actions ac=new Actions(driver);
		    ac.doubleClick(doubleclick).perform();
		    
		    Alert al=driver.switchTo().alert();
		    al.accept();
		    Thread.sleep(1000);
		    
		    WebElement alerBox=driver.findElement(By.xpath("//button[@onclick=\"generateAlertBox()\"]"));
		    alerBox.click();
		    al.accept();
		    Thread.sleep(1000);

		    WebElement alertBox2=driver.findElement(By.xpath("//button[@onclick=\"generateConfirmBox()\"]"));
		    alertBox2.click();
		    Thread.sleep(1000);
		    //al.accept();
		    al.dismiss();	
		    
		    WebElement text1=driver.findElement(By.id("demo"));
		    String s=text1.getText();
		    System.out.println(s);
		    
		    WebElement dragDrop=driver.findElement(By.id("myImage"));
		    WebElement textBox1=driver.findElement(By.id("targetDiv"));
		    Thread.sleep(1000);
		    ac.dragAndDrop(dragDrop, textBox1).perform();
		    //
		    ac.clickAndHold(dragDrop).moveToElement(textBox1).release().perform();
		    WebElement hover=driver.findElement(By.id("menu-item-97"));
		   // WebElement hover1=driver.findElement(By.xpath("//div[@id=\"primary-menu\"]/child::ul/child::li[3]"));
		   // WebElement hover2=driver.findElement(By.xpath("//div[@id=\"primary-menu\"]/ul/li[3]"));
		    ac.moveToElement(hover).perform();
		    driver.findElement(By.id("menu-item-310")).click();
		    driver.navigate().back();
		    Thread.sleep(1000);
		    WebElement right=driver.findElement(By.linkText("This is a link"));
		    Thread.sleep(1000);
		    ac.contextClick(right).perform();
		    textBox.clear();
		    ac.click(textBox).keyDown(Keys.SHIFT).sendKeys("sathya").perform();
		    ac.click(textBox).keyDown(Keys.SHIFT).sendKeys("ravi").perform();
		    System.out.println(driver.findElement(By.tagName("h2")).getText());
	        System.out.println("Program executed successfully");
            driver.close();
}
}
