package bugtesting;


	import java.time.Duration;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.Test;
	//import org.openqa.selenium.edge.EdgeDriver;

	public class Base {

	WebDriver driver;	//browser opening
	@BeforeMethod
	public void initializeBrowser() 
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\Downloads\\SELENIUM\\chromedriver.exe");
		driver=new ChromeDriver();
	driver.get("https://with-bugs.practicesoftwaretesting.com/#");	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//implicit wait syntax
	driver.manage().window().maximize();//maximize the window

	}
	@Test
	public void browserCommands() {
		String title=driver.getTitle();
		System.out.println(title);
	}
	@AfterMethod
	public void browserQuit() {
		driver.quit();
		//driver.close();
	}
		
}
