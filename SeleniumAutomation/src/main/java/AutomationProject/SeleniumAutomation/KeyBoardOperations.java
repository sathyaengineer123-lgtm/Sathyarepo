package AutomationProject.SeleniumAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardOperations {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/contact/");
		WebElement firstName=driver.findElement(By.id("wpforms-161-field_0"));
		WebElement lastName=driver.findElement(By.id("wpforms-161-field_0-last"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		//js.executeScript("document.getElementById('wpforms-161-field_0').value='ravi';");
		js.executeScript("arguments[0].value='ravi';", firstName);
		Actions ac=new Actions(driver);
		ac.click(firstName).keyDown(Keys.SHIFT).sendKeys("Sathya").perform();    //it will type the letters in capital
	    //ac.click(firstName).sendKeys(Keys.SHIFT,"Sathya").perform();           //it will type the letters as like the input we gave
		firstName.sendKeys(Keys.CONTROL,"a");
		Thread.sleep(1000);
		firstName.sendKeys(Keys.CONTROL,"c");
		Thread.sleep(1000);
		lastName.click();
		lastName.sendKeys(Keys.CONTROL,"v");
		Thread.sleep(1000);
		lastName.sendKeys(Keys.CONTROL,"a");
        Thread.sleep(1000);
		lastName.sendKeys(Keys.CONTROL,"x");
		Thread.sleep(2000);
		lastName.sendKeys(Keys.CONTROL,"z");
		//js.executeScript("window.scrollBy(0,500);");
		Thread.sleep(2000);
		js.executeScript("arguments[0].scrollIntoView(true);", firstName);
		Thread.sleep(2000);
		js.executeScript("document.getElementById('wpforms-submit-161').click();");     //click on a button
		Thread.sleep(1000);
//		js.executeAsyncScript("document.getElementById('wpforms-161-field_2').click();"); //click on a web element
//		Thread.sleep(1000);
        driver.close();
	}

}
