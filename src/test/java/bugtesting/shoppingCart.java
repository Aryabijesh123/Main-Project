package bugtesting;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class shoppingCart extends Base{
	 @Test
	    public void addProductToCartTest() throws InterruptedException {

	        // Search product
	        WebElement searchBox = driver.findElement(By.xpath("//input[@placeholder='Search']"));
	        searchBox.sendKeys("Hammer");
	        searchBox.sendKeys(Keys.ENTER);

	        Thread.sleep(2000);

	        // Click first product
	        driver.findElement(By.xpath("(//a[contains(@href,'/product')])[1]")).click();

	        Thread.sleep(2000);

	        // Click Add to Cart
	        driver.findElement(By.xpath("//button[contains(text(),'Add to cart')]")).click();

	        Thread.sleep(2000);

	        // Click Cart icon
	        driver.findElement(By.xpath("//a[contains(@href,'/checkout')]")).click();

	        Thread.sleep(2000);

	        // Verify product is present in cart
	        WebElement cartProduct = driver.findElement(
	                By.xpath("//*[contains(text(),'Hammer')]"));

	        Assert.assertTrue(cartProduct.isDisplayed(), "Product not added to cart");
	    }
}
