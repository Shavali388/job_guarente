package myday1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClass {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/selectable");
		driver.manage().window().maximize();
		WebElement element=driver.findElement(By.xpath("//div[@id='demo-tabpane-list']/ul/li[2]"));
		Actions action=new Actions(driver);
		//action.click(element).perform();
		action.keyDown(Keys.SHIFT).moveToElement(element).click().perform();
	}

}
