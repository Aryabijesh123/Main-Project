package bugtesting;


	//import base.BaseClass;
	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebElement;
	import org.testng.Assert;
	import org.testng.annotations.Test;

	public class SearchField extends Base {

	    @Test(priority = 1)
	    public void validSearchTest() throws InterruptedException {

	        // Locate search box
	        WebElement searchBox = driver.findElement(By.xpath("//input[@placeholder='Search']"));
	        searchBox.sendKeys("Hammer");
	        searchBox.sendKeys(Keys.ENTER);

	        Thread.sleep(2000);

	        // Verify search results are displayed
	        WebElement productTitle = driver.findElement(By.xpath("//*[contains(text(),'Hammer')]"));
	        Assert.assertTrue(productTitle.isDisplayed());
	    }

	    @Test(priority = 2)
	    public void invalidSearchTest() throws InterruptedException {

	        driver.get("https://with-bugs.practicesoftwaretesting.com/#/");

	        WebElement searchBox = driver.findElement(By.xpath("//input[@placeholder='Search']"));
	        searchBox.sendKeys("InvalidProduct123");
	        searchBox.sendKeys(Keys.ENTER);

	        Thread.sleep(2000);

	        // Verify No results message
	        WebElement noResultMsg = driver.findElement(
	                By.xpath("//*[contains(text(),'No results found')]"));

	        Assert.assertTrue(noResultMsg.isDisplayed());
	    }
}
