package tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.LaunchBase;
import pages.DashboardPage;
import pages.LoginPage;

public class DashboardTests extends LaunchBase{
	
    public void login() {

        LoginPage lp = new LoginPage(d);

        lp.enterUsername("Admin");
        lp.enterPass("admin123");
        lp.LoginB();
    }
	
	
	@Test(priority=1)
	public void testInfo() {
 
		login();
		
		DashboardPage dp = new DashboardPage(d);
		dp.InfoDetails();
		
		System.out.println(d.getTitle());
		
		String name = dp.empName();
		System.out.println("Emp first name: "+ name);
		
		Assert.assertNotNull(name);
		Assert.assertFalse(name.isEmpty(), "Emp name is empty");
		
	}
	
	@Test(priority=2)
	public void logout() {
		 
		

		DashboardPage dp = new DashboardPage(d);
		  
		dp.Drpdwn(); 
		dp.loggigout();
	
		  WebDriverWait wait = new WebDriverWait(d, Duration.ofSeconds(10));

		    wait.until(ExpectedConditions.urlToBe(
		        "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"));
		    
		    Assert.assertTrue(d.getCurrentUrl().contains("/auth/login"));
		
	}
	
	@Test(priority = 3)
	public void loginDependencyDemo() {

	   login();

	   Assert.assertTrue(
		        d.getCurrentUrl().contains("/dashboard/index"),
		        "Login failed - Dashboard was not displayed"
		    );
	   
	} 
	
	
	@Test(priority = 4, dependsOnMethods = "loginDependencyDemo")
	public void dashboardDependencyDemo() {

	    DashboardPage dp = new DashboardPage(d);
	    dp.InfoDetails();

	    String name = dp.empName();
	    
	    Assert.assertNotNull(name, "Employee name iss null");
	    Assert.assertFalse(name.isEmpty(), "Employee name is empty");

	    System.out.println("Employee name: " + name);
	}

}
