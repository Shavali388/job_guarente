package day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtonDemo2 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Create new account")).click();
		WebElement radioBtn=driver.findElement(By.xpath("(//input[@class='_8esa'])[2]"));
		boolean butDisplay=radioBtn.isDisplayed();
		if(butDisplay==true)
		{
			System.out.println("Male radio button in fb displaying as expected");
		}
		else
		{
			System.out.println("Male radio button in fb is not displaying as expected");
		}
		boolean butEnable=radioBtn.isEnabled();
		if(butEnable==true)
		{
			System.out.println("Male radio button in fb is enabled as expected");
		}
		else
		{
			System.out.println("Male radio button in fb is not enabled as expected");
		}
		
		boolean butselected=radioBtn.isSelected();
		if(butselected==false)
		{
			System.out.println("Male radio button in fb is not selected,reached expectation");
		}
		else
		{
			System.out.println("Male radio button in fb is  selected,not reached expectation");
		}
		radioBtn.click();
		boolean butselected1=radioBtn.isSelected();
		if(butselected1==true)
		{
			System.out.println("Male radio button in fb is  selected,reached expectation");
		}
		else
		{
			System.out.println("Male radio button in fb is  not selected,not reached expectation");
		}
		
		driver.quit();
	}

}
