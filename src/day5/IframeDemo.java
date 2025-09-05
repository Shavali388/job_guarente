package day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class IframeDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/LENOVO/AppData/Local/Microsoft/Windows/INetCache/IE/0PDO33GP/me[1].html");
		driver.manage().window().maximize();
		// WebElement fname=driver.findElement(By.id("frame1"));
		// driver.switchTo().frame(fname);//through webelement
		// driver.switchTo().frame(1);//through index
		driver.switchTo().frame("frame1");// through id or name
		String date = driver.findElement(By.xpath("//span[text()='Tuesday, 28 January 2014']")).getText();
		System.out.println(date);
		driver.switchTo().defaultContent();
		driver.findElement(By.xpath("//input[@id='text1' and @name='Town']")).sendKeys("Hyderabad");

	}

}
