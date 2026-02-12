package AutomationProject.SeleniumAutomation;

import java.util.Arrays;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddCart {

	public static void main(String[] args) throws InterruptedException {
		String[] product= {"Cucumber", "Brocolli", "Beetroot"};
		int j=0;
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		List<WebElement> products=driver.findElements(By.cssSelector("h4[class=\"product-name\"]"));		
	   	for(int i=0;i<products.size();i++)
	   	{
	   		//format it to get to actual veg name
	   		String[] p=products.get(i).getText().split("-");
	   		//Brocolli - 1 Kg
	   		//Brocolli  1 Kg
	   		//name[0]=Brocolli, name[1]=1 Kg
	   		String formattedName=p[0].trim();
	   		//check whether the name extracted is present in the arraylist or not
	   		//covert array to array list
	   		List<String> list = Arrays.asList(product);
	   		if(list.contains(formattedName))   //if(p.contains("cucumber") if we need to select specific item
	   		{
	   			j++;
	   			Thread.sleep(1000);
	   		driver.findElements(By.xpath("//div[@class=\"product-action\"]/button")).get(i).click(); //click on add to cart
	   		//Thread.sleep(6000);
	   		//break; //used for a specific item from the loop
	   		if(j==product.length)
	   		{
	   			break;
	   		}
	   		}
	   		}
	   		
	   		}
			}

	   	
	
        
	

