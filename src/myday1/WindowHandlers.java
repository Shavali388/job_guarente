package myday1;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandlers {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.gmail.com");
		//String title=driver.getTitle();
		driver.manage().window().maximize();
		String parentWindow=driver.getWindowHandle();
		//System.out.println("parentWindow :"+parentWindow);
		driver.findElement(By.xpath("//a[contains(text(),'Learn more about')]")).click();
		//String parenTitle=driver.getTitle();
		
		Set<String> windows=driver.getWindowHandles();
		
		for(String windohandle:windows)
		{
			if(!parentWindow.equals(windohandle))
			{
				driver.switchTo().window(windohandle);
			//System.out.println(windohandle+driver.getTitle());
			String text=driver.findElement(By.xpath("//h1[text()='Browse Chrome as a guest']")).getText();
		System.out.println(text);
			}
			}
		driver.switchTo().window(parentWindow);
	}

}
