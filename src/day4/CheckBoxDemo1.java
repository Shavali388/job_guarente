package day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBoxDemo1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demos.devexpress.com/aspxeditorsdemos/ListEditors/MultiSelect.aspx");
		driver.manage().window().maximize();
		WebElement checkBox=driver.findElement(By.id("ContentHolder_lbFeatures_LBI0C"));
		
		boolean chBoxDisplay=checkBox.isDisplayed();
		if(chBoxDisplay==true)
		{
			System.out.println("3G CheckBox displaying as expected");
		}
		else
		{
			System.out.println("3G CheckBox is not displaying as expected");
		}
		boolean chBoxEnable=checkBox.isEnabled();
		if(chBoxEnable==true)
		{
			System.out.println("3G CheckBox is enabled as expected");
		}
		else
		{
			System.out.println("3G CheckBox is not enabled as expected");
		}
		
		boolean bchBoxselected=checkBox.isSelected();
		if(bchBoxselected==false)
		{
			System.out.println("3G CheckBox is not selected,reached expectation");
		}
		else
		{
			System.out.println("3G CheckBox is  selected,not reached expectation");
		}
		checkBox.click();
		Thread.sleep(2000);
		boolean chBoxselected1=checkBox.isSelected();
		if(chBoxselected1==true)
		{
			System.out.println("3G CheckBox is  selected,reached expectation");
		}
		else
		{
			System.out.println("3G CheckBox is  not selected,not reached expectation");
		}
		
		//driver.quit();
	}

	}


