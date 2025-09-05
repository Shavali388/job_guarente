package task1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WaterMarkDemo {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/LENOVO/AppData/Local/Microsoft/Windows/INetCache/IE/N3F3F7KI/RBGTECHNOLOGIES[1].HTML");
	WebElement watermark= driver.findElement(By.id("name"));
	String actualWatermark=watermark.getAttribute("placeholder");
	String expectedWatermark="Enter your name";
	if(actualWatermark.equals(expectedWatermark))
	{
		System.out.println("watermark reached the expectation");
		System.out.println(actualWatermark);
	}
	else
	{
		System.out.println("watermark not reached the expectation");	
	}
	driver.quit();
	}

}
