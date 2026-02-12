package TestNGProjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class TestCaseCreation {
	        WebDriver driver;   //assign it as global variable because if we initialize with in one method means that can't be accessible by another method
	    	@Test(priority=1)
			void test()
			{
				System.out.println("Hello");	
			}
			
			@Test(priority=2)  //based on priority test cases will execute otherwise executes based on alphabetical order
			void test2()
			{
				System.out.println(driver.getTitle());
			
			}
			
			@Test(priority=3)
			void Atest()
			{
				System.out.println("Welcome");
			
			}
			
			@Test(priority=0)    //when we did not give priority by default it will takes the priority as 0 
			void Btest()
			{
				System.out.println("Hey !!");
			
			}

			@Test(priority=-1)  //when multiple test cases are in same priority it will execute based on alphabetical order
			void Ctest()
			{
				System.out.println("Hello World!!");
			
			}
			
			@BeforeTest
			void login()
			{
				    System.out.println("SathyaRavi");
				    driver= new ChromeDriver();
					driver.manage().window().maximize();
					driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
			}
			
			@AfterTest
			void closeBrowser()
			{
				System.out.println("Done");
				driver.close();
			}
			
			@BeforeMethod
			void functionA()
			{
				System.out.println("Started");
			}
			
			@AfterMethod
			void functionB()
			{
				System.out.println("Ended!!");
			}
			
			@BeforeClass
			void All1()
			{
				System.out.println("Initiated !!");
			}
			
			@AfterClass
			void All2()
			{
				System.out.println("Processed  !!");
			}
}
