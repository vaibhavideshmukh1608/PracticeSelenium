package test;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class SimpleLoginTest {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(3));
		
		WebElement userName=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));				
		userName.sendKeys("Admin");
		WebElement password=driver.findElement(By.name("password"));
		password.sendKeys("admin123");
		driver.findElement(By.cssSelector("*[type='submit']")).click();
		
		String dashboardPage=wait.until(ExpectedConditions.visibilityOfElementLocated
				(By.xpath("//span/h6[text()='Dashboard']"))).getText();
		if(dashboardPage.contains("abc")) {
			System.out.println("Login is successful");
		}
		else {
			System.out.println("Login is Failed");
		}
		
		driver.quit();

	}

}
