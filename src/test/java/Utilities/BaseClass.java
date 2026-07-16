package Utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseClass 
{
public static WebDriver driver;

public void Setup()
{
	ChromeOptions options=new ChromeOptions();
	//options.addArguments("--start-maximized");
	//options.addArguments("--incognito");
	//options.addArguments("--start-maximized");
	options.addArguments("--headless=new");
	driver=new ChromeDriver(options);
	driver.get("https://www.flipkart.com/");
	//driver.manage().window().maximize();
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
}

}
