package task1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class InputBoxDemo {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/LENOVO/AppData/Local/Microsoft/Windows/INetCache/IE/N3F3F7KI/RBGTECHNOLOGIES[1].HTML");
		WebElement nameBoxElement= driver.findElement(By.id("name"));
		boolean boxDisplay=nameBoxElement.isDisplayed();
		boolean boxEnable=nameBoxElement.isEnabled();
		if(boxDisplay!=false)
		{
			System.out.println("Name input box is displaying");
		}
		else
		{
			System.out.println("Name input box is not displaying");	
		}
		if(boxEnable!=false)
		{
			System.out.println("Name input box is Enabled");
		}
		else
		{
			System.out.println("Name input box is not Enabled");	
		}
		nameBoxElement.sendKeys("Shaikshavali");
		String nameBoxvalue=nameBoxElement.getAttribute("value");
		System.out.println("Entered name in the input box is: "+nameBoxvalue);
		driver.quit();
		
	}

}
