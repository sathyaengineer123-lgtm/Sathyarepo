package AutomationProject.SeleniumAutomation;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class BasicCommands 
{
	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver=new ChromeDriver();  //To launch the chrome browser
		//WebDriver driver1=new EdgeDriver();  //To launch the edge browser
		driver.manage().window().maximize();   
		Thread.sleep(3000);                   //waiting command
		driver.get("https://www.flipkart.com/");
		//driver.manage().window().minimize();
		System.out.println(driver.getTitle());
		String S=driver.getCurrentUrl();
		System.out.println(S);
		System.out.println(driver.getPageSource());
//		driver.close();
//		driver.quit();
	}
}
