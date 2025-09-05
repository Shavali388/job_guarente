package day6;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandleDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html#google_vignette");
		driver.findElement(By.id("newWindowsBtn")).click();
		Set<String> windowHandles=driver.getWindowHandles();
		Iterator<String> windows=windowHandles.iterator();
		String parentWindow=windows.next();
		String childWindow1=windows.next();
		String childWindow2=windows.next();
		driver.switchTo().window(childWindow1);
		System.out.println(driver.getTitle());
		String childText=driver.findElement(By.xpath("//*[@id=\"Blog1\"]/div[1]/div/div[1]/div[1]/div/h1")).getText();
		System.out.println("childText :"+childText);
		driver.switchTo().window(childWindow2);
		System.out.println(driver.getTitle());
		String childText1=driver.findElement(By.xpath("//*[@id=\"Blog1\"]/div[1]/div/div[1]/div[1]/div/h1")).getText();
		System.out.println("childText :"+childText1);
		driver.switchTo().window(parentWindow);
		
	}

}
