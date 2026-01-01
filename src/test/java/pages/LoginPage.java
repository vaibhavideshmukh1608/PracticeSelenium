package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	//locators
	
	By username=By.name("username");
	By password=By.name("password");
	By loginBtn=By.cssSelector("*[type='submit']");
	By successlogin=By.xpath("//span/h6[text()='Dashboard']");
	By failLogin=By.xpath("//p[text()='Invalid credentials']");
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	//Actions
	public void enterUsername(String user) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(username))
		.sendKeys(user);
	}
	
	public void enterPasword(String pass) {
		driver.findElement(password).sendKeys(pass);
	}
	
	public void clickLogin() {
		driver.findElement(loginBtn).click();
	}
	
	public String successLoginCheck() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(successlogin)).getText();
	}
	
	public String failLoginCheck() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(failLogin)).getText();
	}
	
	
	

}
