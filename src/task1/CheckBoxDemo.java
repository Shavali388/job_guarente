package task1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBoxDemo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/LENOVO/AppData/Local/Microsoft/Windows/INetCache/IE/N3F3F7KI/RBGTECHNOLOGIES[1].HTML");
		WebElement checkBoxEle= driver.findElement(By.xpath("//input[@id='terms']"));
		boolean checkBoxDisplay=checkBoxEle.isDisplayed();
		boolean checkBoxEnable=checkBoxEle.isEnabled();
		if(checkBoxDisplay==true)
		{
			System.out.println("Accept Terms & Conditions checkbox is displaying");
		}
		else
		{
			System.out.println("Accept Terms & Conditions checkbox is not displaying");	
		}
		if(checkBoxEnable==true)
		{
			System.out.println("Accept Terms & Conditions checkbox is Enable");
		}
		else
		{
			System.out.println("Accept Terms & Conditions checkbox is not Enable");	
		}
		checkBoxEle.click();
		boolean checkBoxSel=checkBoxEle.isSelected();
		if(checkBoxSel==true)
		{
			System.out.println("Accept Terms & Conditions checkbox is Selected");
		}
		else
		{
			System.out.println("Accept Terms & Conditions checkbox is not Selected");	
		}
		Thread.sleep(2000);
		checkBoxEle.click();
		if(checkBoxSel==true)
		{
			System.out.println("Accept Terms & Conditions checkbox is disSelected");
		}
		else
		{
			System.out.println("Accept Terms & Conditions checkbox is not disSelected");	
		}
		String checBoxName=driver.findElement(By.xpath("//label[contains(text(),'Terms')]")).getText();
		System.out.println("CheckBox name is: "+checBoxName);
		driver.quit();
	}

}
