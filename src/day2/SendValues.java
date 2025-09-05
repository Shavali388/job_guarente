package day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendValues {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.gmail.com");
		driver.findElement(By.id("identifierId")).sendKeys("shavali");
		driver.findElement(By.id("identifierId")).clear();
		Thread.sleep(2000);
		driver.findElement(By.id("identifierId")).sendKeys("shavali");

	}

}
