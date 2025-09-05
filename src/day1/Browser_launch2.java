package day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class Browser_launch2  {

	public static void main(String[] args) {

		 WebDriver driver=new ChromeDriver();
		// driver.get("https://rbgtechnologies.com");
		 //driver.get("https://www.google.com/");
		 //driver=new FirefoxDriver();
		 driver.get("https://www.gmail.com");
		 driver.manage().window().maximize();
		// driver.navigate().back();
		// driver.manage().window().minimize();
		 driver.findElement(By.linkText("Learn more about using Guest mode")).click();
		 //driver.close();
		 driver.quit();


	}

	
}
