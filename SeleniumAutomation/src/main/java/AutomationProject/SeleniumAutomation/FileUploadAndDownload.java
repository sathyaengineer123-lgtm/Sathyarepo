package AutomationProject.SeleniumAutomation;
import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver; 

public class FileUploadAndDownload {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.leafground.com/");
		 WebElement w=driver.findElement(By.id("menuform:j_idt43"));
		 w.click();
		 WebElement w1=driver.findElement(By.id("menuform:m_file"));
		 w1.click();
		 Thread.sleep(1000);
		 /*File upload using normal web driver method*/
		 WebElement uploadBtn = driver.findElement(By.cssSelector("input[id=\"j_idt88:j_idt89_input\"]")); 
		 //WebElement uploadBtn1 = driver.findElement(By.cssSelector("form[id=\"j_idt88\"] input[type=\"file\"]"));   //mandatory to include input type='file
		 //uploadBtn.sendKeys("D:\\Selenium\\Sample Data.docx");   //word file inside a folder in D drive
		 //uploadBtn.sendKeys("C:\\Users\\SathyaRavi\\Manual Testing notes\\Docs\\Agent.txt"); //Text file
		 uploadBtn.sendKeys("C:\\Users\\SathyaRavi\\Manual Testing notes\\Docs\\QS-SOW-CASG- Quadra001-V1-QA01- EMS Mobile Application Test Cases.xlsx");  //xlsx excel file
		 //uploadBtn.sendKeys("C:\\Users\\SathyaRavi\\Manual Testing notes\\End-to-End QA Interview Preparation Notes.pdf");  //PDF file inside a sub folder in c drive
//		 /*File upload using java script executor method*/
//		 JavascriptExecutor js = (JavascriptExecutor) driver;
//		 js.executeScript("arguments[0].style.display = 'block';", uploadBtn);  // Make visible
//		 js.executeScript("arguments[0].style.visibility = 'visible';", uploadBtn);
//		 uploadBtn.sendKeys("D:\\Selenium\\Sample Data.docx");
		 System.out.println("Visible: " + uploadBtn.isDisplayed());  // Should be true after JS
		 System.out.println("Tag: " + uploadBtn.getTagName());  // Should be "input"
		 System.out.println("Type: " + uploadBtn.getAttribute("type"));  // Should be "file"
		 File file = new File("D:\\Selenium\\Sample Data.docx");
		 System.out.println("File exists: " + file.exists());
		 System.out.println(driver.findElement(By.className("ui-fileupload-filename")).getText());
		 driver.findElement(By.id("j_idt93:j_idt95")).click();    //to download a file
		 WebElement i=driver.findElement(By.cssSelector("div[id=\"j_idt97:j_idt98\"] input[type=\"file\"]"));
     	 i.sendKeys("D:\\Important programs.png");      //image file from the first level of D drive
     	 Thread.sleep(2000);
		 WebElement j=driver.findElement(By.cssSelector("div[id=\"j_idt97:j_idt98\"] input[type=\"file\"]"));
		 j.sendKeys("C:\\Users\\SathyaRavi\\Manual Testing notes\\Docs\\WhatsApp Image 2025-10-30 at 10.47.54 PM.jpeg"); 
		 driver.findElement(By.cssSelector("button[class=\"ui-fileupload-cancel ui-button ui-widget ui-state-default ui-corner-all ui-button-icon-only\"]")).click();
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("//button[@class=\"ui-fileupload-upload ui-button ui-widget ui-state-default ui-corner-all ui-button-text-icon-left\"]")).click();
		 Thread.sleep(2000);
//		 j.sendKeys("C:\\Users\\SathyaRavi\\Manual Testing notes\\Docs\\Selenium.png, C:\\Users\\SathyaRavi\\Manual Testing notes\\Docs\\WhatsApp Image 2025-10-30 at 10.47.54 PM.jpeg");
		 WebElement k=driver.findElement(By.cssSelector("div[id=\"j_idt97:j_idt98\"] input[type=\"file\"]"));
		 k.sendKeys("C:\\Users\\SathyaRavi\\Manual Testing notes\\Docs\\Screenshot 2023-01-09 115631.png");
		 Thread.sleep(1000);
		 driver.findElement(By.cssSelector("span[class=\"ui-button-icon-left ui-icon ui-c ui-icon-cancel\"]")).click();	 
		 driver.close();
	}

}
