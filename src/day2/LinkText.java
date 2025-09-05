package day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkText {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		//WebElement link=driver.findElement(By.linkText("Forgotten password?"));
		WebElement link=driver.findElement(By.partialLinkText("Forgotten"));
		link.click();
	}

}
