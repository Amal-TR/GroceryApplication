package Testcases;

import org.testng.annotations.Test;

public class DependsonMEthod {
 
  public void method1() {
	  System.out.println("First method");
	  
  }
  @Test(dependsOnMethods = "method1")
 public void method2() {
	 System.out.println("Second method");
  }
}