package TestNGdependancy;

import org.testng.annotations.Test;

public class d2 {
	@Test(priority=0, groups="one")
	public void n()
	{
		System.out.println("visiting");
	}
	@Test(priority=1, groups="one")
	public void o()
	{
		System.out.println("login");
	}
	@Test(priority=2, dependsOnGroups="one")
	public void m()
	{
		System.out.println("m");
	}

}
