package AutomationProject.SeleniumAutomation;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		 driver.get("https://www.browserstack.com/");
		 List<WebElement> link=driver.findElements(By.tagName("a"));
		 System.out.println(link.size());           //get the count of link present in the page
		 for(WebElement br:link)
		 {
			 String url=br.getAttribute("href");	
			 linkverification(url);
		 }
	}
		 public static void linkverification(String url) throws IOException 
		 {
			 URL link=new URL(url);
			 HttpURLConnection http=(HttpURLConnection)link.openConnection();
			 http.connect();
			 if(http.getResponseCode()==200)
			 {
				 System.out.println(url+"-"+http.getResponseCode()+"-"+http.getResponseMessage());
			 }
			 else 
				 {
			     System.out.println(url+"-"+http.getResponseCode()+"-"+http.getResponseMessage()+"-"+ "is broken link");

				 }
			}
			 
		 }
	



