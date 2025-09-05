package day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class LoginButton {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		WebElement button=driver.findElement(By.name("login"));
		boolean butDisplay=button.isDisplayed();
		if(butDisplay==true)
		{
			System.out.println("Login button displaying as expected");
		}
		else
		{
			System.out.println("Login button is not displaying as expected");
		}
		boolean butEnable=button.isEnabled();
		if(butEnable==true)
		{
			System.out.println("Login button is enabled");
		}
		else
		{
			System.out.println("Login button is not enabled");
		}
		String actualBtnText=button.getText();
		String expectedBtnText="Log In";
		if(actualBtnText.equals(expectedBtnText))
		{
			System.out.println("Button name reached the expectation");
		}
		else
		{
			System.out.println("Button name not reached the expectation");
		}
		button.click();
		driver.quit();
		

	}

}
