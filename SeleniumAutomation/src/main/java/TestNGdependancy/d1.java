package TestNGdependancy;

import org.testng.annotations.Test;

public class d1 {
	//dependsOnMethod()
	@Test(priority = 1)
	public void v()
	{
		System.out.println("visiting");
	}
	@Test(priority = 0, dependsOnMethods = "v")
	public void l()
	{
		System.out.println("login");
	}
}
