package day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtonDemo1 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("http://demo.guru99.com/test/newtours/reservation.php");
		driver.manage().window().maximize();
		WebElement radioBtn=driver.findElement(By.xpath("//input[@name='tripType'][2]"));
		boolean butDisplay=radioBtn.isDisplayed();
		if(butDisplay==true)
		{
			System.out.println("One Way button displaying as expected");
		}
		else
		{
			System.out.println("One Way button is not displaying as expected");
		}
		boolean butEnable=radioBtn.isEnabled();
		if(butEnable==true)
		{
			System.out.println("One way button is enabled as expected");
		}
		else
		{
			System.out.println("One way button is not enabled as expected");
		}
		
		boolean butselected=radioBtn.isSelected();
		if(butselected==false)
		{
			System.out.println("One way button is not selected,reached expectation");
		}
		else
		{
			System.out.println("One way button is  selected,not reached expectation");
		}
		radioBtn.click();
		boolean butselected1=radioBtn.isSelected();
		if(butselected1==true)
		{
			System.out.println("One way button is  selected,reached expectation");
		}
		else
		{
			System.out.println("One way button is  not selected,not reached expectation");
		}
		
		driver.quit();
	}

}
