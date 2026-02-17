package bugtesting;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CreateAccount extends Base {
	@Test
    public void customerRegistrationTest() throws InterruptedException {

        // Click Sign In
        driver.findElement(By.xpath("//a[contains(text(),'Sign in')]")).click();

        Thread.sleep(2000);

        // Click Register link
        driver.findElement(By.xpath("//a[contains(text(),'Register')]")).click();

        Thread.sleep(2000);

        // Fill Registration Form
        driver.findElement(By.id("first_name")).sendKeys("Arya");
        driver.findElement(By.id("last_name")).sendKeys("Tester");
        driver.findElement(By.id("dob")).sendKeys("01-01-1995");
      driver.findElement(By.id("address")).sendKeys("emblakkattu");
        //driver.findElement(By.id("street")).sendKeys("123 Main Street");
        driver.findElement(By.id("postcode")).sendKeys("600001");
        driver.findElement(By.id("city")).sendKeys("Chennai");
        driver.findElement(By.id("state")).sendKeys("India");

        Select state = new Select(driver.findElement(By.id("country")));
        state.selectByVisibleText("India");

       
        driver.findElement(By.id("phone")).sendKeys("9876543210");

        // Use unique email (important to avoid duplicate error)
        driver.findElement(By.id("email"))
                .sendKeys("arya" + System.currentTimeMillis() + "@test.com");

        driver.findElement(By.id("password")).sendKeys("Test@123");

        // Click Register button
        driver.findElement(By.xpath("//button[contains(text(),'Register')]")).click();

        Thread.sleep(3000);

        // Verify registration success (redirect to login page)
        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
    }
}
