package Day38;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Mytest {

	
	@Test(priority=1)
	void test()
	{
		Assert.assertEquals(1,1);;
	}
	
	@Test(priority=2)
	void test1()
	{
		Assert.assertEquals("A","B");
	}
	
	@Test(priority=3, dependsOnMethods= {"test1"} )
	void test2()
	{
		Assert.assertEquals(1, 1);
	}
	
	
	
	
	
}
