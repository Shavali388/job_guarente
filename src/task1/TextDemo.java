package task1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextDemo {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/LENOVO/AppData/Local/Microsoft/Windows/INetCache/IE/N3F3F7KI/RBGTECHNOLOGIES[1].HTML");
		WebElement textElement= driver.findElement(By.xpath("//h1[contains(text(),'Welcome to RBG')]"));
		boolean textverification=textElement.isDisplayed();
		if(textverification==true)
		{
			System.out.println("Text is displaying");
		}
		else
		{
			System.out.println("Text is not displaying");
		}
		String actualText=textElement.getText();
		String expectedText="Welcome to RBG Technologies";
		if(actualText.equals(expectedText))
		{
			System.out.println(actualText);
		}
		else
		{
			System.out.println("text not matching");
		}
		String size=textElement.getCssValue("font-size");
		String font=textElement.getCssValue("font-family");
		String color=textElement.getCssValue("color");
		System.out.println("Font size is: "+size+"; Font colour is: "+color+" ; Font family is: "+font);
		driver.quit();
	}

}
