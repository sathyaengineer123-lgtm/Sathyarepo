package TestNGProjects;

import static org.testng.Assert.assertFalse;

import org.testng.annotations.Test;

public class PriorityTestNg {
	public class priority 
	{
		@Test(priority=0, description="first", invocationCount = 10, enabled=false, groups="one")
		public void a()
		{
			System.out.println("test case 1");
		}
		@Test(priority=1, groups="one",timeOut = 3000)
		public void m() throws InterruptedException
		{
			//Thread.sleep(2000);
			//Thread.sleep(5000);
			System.out.println("test case 2");
		}
		@Test(priority=2, description="last", groups="two")
		public void b()
		{
			System.out.println("test case 3"); 
		}

	}

}
