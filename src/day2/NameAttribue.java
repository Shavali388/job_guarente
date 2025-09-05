package day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NameAttribue {

	public static void main(String[] args) 
	{
		WebDriver driver=new ChromeDriver();
		//driver.get("https://www.facebook.com/");
		//WebElement loginBut=driver.findElement(By.name("login"));
		//loginBut.click();
		driver.get("https://www.gmail.com");
		WebElement nameBox=driver.findElement(By.name("identifier"));
		nameBox.sendKeys("shavali");
		driver.quit();
			
	}

}
