package myday1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FbInputCheck {

	public static void main(String[] args) {
		String input="shavali2009@gmail.com";
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		WebElement inputEmail= driver.findElement(By.id("email"));
		boolean emailDisplay=inputEmail.isDisplayed();
		
		System.out.println(
				emailDisplay 
        		? "Email input textbox  is Displayed as Expected" 
        				: "Check box is not Displayed as Expected");
		boolean emailEnable=inputEmail.isDisplayed();
		System.out.println(
				emailEnable 
        		? "Email input textbox is enabled as Expected" 
        				: "Check box is not enabled as Expected");
		
		inputEmail.sendKeys("shavali2009@gmail.com");
		String getInput=inputEmail.getAttribute("value");
		if(input.equals(getInput))
		{
			System.out.println("data entered is correct as expected");
		}
		else
		{
			System.out.println("data entered is not correct as expected");
		}
		

	}

}
