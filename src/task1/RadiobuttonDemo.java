package task1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadiobuttonDemo {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///E:/notes/RBG/websites/RBGTECHNOLOGIES.HTML");
		WebElement manualElement= driver.findElement(By.xpath("//input[@value='manual']"));
		WebElement autoElement= driver.findElement(By.xpath("//*[@id=\"registrationForm\"]/div[1]/label[2]/input"));
		boolean manualDisplay=manualElement.isDisplayed();
		boolean manualEnable=manualElement.isEnabled();
		if(manualDisplay!=false)
		{
			System.out.println("Manual Radio button is displaying");
		}
		else
		{
			System.out.println("Manual Radio button is not displaying");	
		}
		if(manualEnable!=false)
		{
			System.out.println("Manual Radio button is Enabled");
		}
		else
		{
			System.out.println("Manual Radio button is not Enabled");	
		}
		boolean autoButtonDisplay=autoElement.isDisplayed();
		boolean autoButtonEnable=autoElement.isEnabled();
		if(autoButtonDisplay!=false)
		{
			System.out.println("Automation Radio button is displaying");
		}
		else
		{
			System.out.println("Automation Radio button is not displaying");	
		}
		if(autoButtonEnable!=false)
		{
			System.out.println("Automation Radio button is Enabled");
		}
		else
		{
			System.out.println("Automation Radio button is not Enabled");	
		}
		autoElement.click();
		boolean autoButtonSelect=autoElement.isSelected();
		if(autoButtonSelect!=false)
		{
			System.out.println("Automation Radio button is selected");
		}
		else
		{
			System.out.println("Automation Radio button is not selected");	
		}
		String selRadioBut=driver.findElement(By.xpath("//label[input[@value='automation']]/text()")).getText();
		System.out.println("Selected Radio button is :"+selRadioBut);
		driver.quit();
	}

}
