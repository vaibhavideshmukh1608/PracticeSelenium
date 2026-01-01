package testCases;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginTest {
	
	WebDriver driver;
	LoginPage loginpage;
	
	@BeforeMethod
	public void setup() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		loginpage=new LoginPage(driver);
	}
	
	@Test(priority=1)
	public void verifySuccessfulLogin() {
		loginpage.enterUsername("Admin");
		loginpage.enterPasword("admin123");
		loginpage.clickLogin();
		String success=loginpage.successLoginCheck();
		Assert.assertTrue(success.contains("Dashboard"),"Login Failed");
	}
	
	@Test(priority=-1)
	public void verifyInvalidLogin() {
		loginpage.enterUsername("abc");
		loginpage.enterPasword("abc");
		loginpage.clickLogin();
		String fail=loginpage.failLoginCheck();
		Assert.assertTrue(fail.contains("Invalid credentials"),"Error message not displayed for invalid login");
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
