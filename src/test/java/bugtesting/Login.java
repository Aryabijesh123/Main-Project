package bugtesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Login extends Base{

	@Test(priority=1)
	public void testValidLogin() {
		driver.navigate().to("https://with-bugs.practicesoftwaretesting.com/#");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		By signInBtn = By.xpath("//a[contains(text(),'Sign in')]");

        wait.until(ExpectedConditions.elementToBeClickable(signInBtn)).click();

        System.out.println("Sign In button clicked successfully.");
		//driver.findElement(By.partialLinkText("log")).click();
	WebElement emailField=driver.findElement(By.xpath("//input[@id='email']"));
	WebElement passwordField=driver.findElement(By.xpath("//input[@id='password']"));
	emailField.sendKeys("abc@gmail.com");
	passwordField.sendKeys("Arya@123");	
	WebElement loginButton=driver.findElement(By.xpath("//input[@type='submit']"));
	loginButton.click();
	String expectedTitle = "My Account";
    String actualTitle = driver.getTitle();

    Assert.assertTrue(actualTitle.contains(expectedTitle),
            "Login Failed - Title does not match!");

    System.out.println("Login Test Passed");

}
	
	@Test(priority=2)
	public void testInvalidLogin() {
		driver.get("https://with-bugs.practicesoftwaretesting.com/#/auth/login");
		WebElement emailField=driver.findElement(By.xpath("//input[@id='email']"));
		WebElement passwordField=driver.findElement(By.xpath("//input[@id='password']"));
		emailField.sendKeys("abc@gmail");
		passwordField.sendKeys("aaaa");
		WebElement loginButton=driver.findElement(By.xpath("//input[@type='submit']"));
		loginButton.click();
	
	}
}
