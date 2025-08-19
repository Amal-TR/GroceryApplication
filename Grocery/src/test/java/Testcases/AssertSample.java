package Testcases;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.AssertJUnit;


import org.testng.annotations.Test;



public class AssertSample {
  @Test
  public void Login() {
	//hard assert
	  System.out.println("Step 1");
	  Assert.assertEquals(1, 2,"Numbers are not equal");
	  System.out.println("Step 2");
	  System.out.println("Step2 will not execute");
  }
}
