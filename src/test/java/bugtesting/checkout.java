package bugtesting;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class checkout extends Base {
	 @Test
	    public void checkoutFlowTest() throws InterruptedException {

	        // -------- LOGIN --------
	        driver.findElement(By.xpath("//a[contains(text(),'Sign in')]")).click();
	        Thread.sleep(2000);

	        driver.findElement(By.id("email"))
	                .sendKeys("customer@practicesoftwaretesting.com");

	        driver.findElement(By.id("password"))
	                .sendKeys("welcome01");

	        driver.findElement(By.xpath("//input[@value='Login']")).click();
	        Thread.sleep(3000);

	        // -------- SEARCH PRODUCT --------
	        WebElement searchBox = driver.findElement(By.xpath("//input[@placeholder='Search']"));
	        searchBox.sendKeys("Hammer");
	        searchBox.sendKeys(Keys.ENTER);
	        Thread.sleep(2000);

	        // -------- OPEN PRODUCT --------
	        driver.findElement(By.xpath("(//a[contains(@href,'/product')])[1]")).click();
	        Thread.sleep(2000);

	        // -------- ADD TO CART --------
	        driver.findElement(By.xpath("//button[contains(text(),'Add to cart')]")).click();
	        Thread.sleep(2000);

	        // -------- GO TO CHECKOUT --------
	        driver.findElement(By.xpath("//a[contains(@href,'/checkout')]")).click();
	        Thread.sleep(2000);

	        // -------- PROCEED CHECKOUT --------
	        driver.findElement(By.xpath("//button[contains(text(),'Proceed to checkout')]")).click();
	        Thread.sleep(2000);

	        // Select Payment Method (Example: Cash on Delivery)
	        driver.findElement(By.xpath("//input[@value='cash-on-delivery']")).click();
	        Thread.sleep(1000);

	        // Place Order
	        driver.findElement(By.xpath("//button[contains(text(),'Confirm')]")).click();
	        Thread.sleep(3000);

	        // -------- VERIFY ORDER SUCCESS --------
	        WebElement successMessage = driver.findElement(
	                By.xpath("//*[contains(text(),'Thank you')]"));

	        Assert.assertTrue(successMessage.isDisplayed(), "Order not placed successfully");
	    }
}
