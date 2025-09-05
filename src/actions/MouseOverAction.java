package actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOverAction {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.com");
		WebElement lang= driver.findElement(By.xpath("(//span[@class='nav-line-2'])[1]"));
		Actions action=new Actions(driver);
		action.moveToElement(lang).perform();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[contains(text(),'Change country/region')]")).click();
		
		
	}

}
