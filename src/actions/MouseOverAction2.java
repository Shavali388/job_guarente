package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOverAction2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Actions action=new Actions(driver);
		WebElement fashion= driver.findElement(By.xpath("//span[text()='Fashion']"));
		action.moveToElement(fashion).perform();
		WebElement mensbottom= driver.findElement(By.xpath("//div[@class='_16rZTH']//child::object//child::a[2]"));
		action.moveToElement(mensbottom).perform();
		WebElement touser=driver.findElement(By.xpath("//div[@class='_31z7R_']//child::object//child::a[2]"));
		action.moveToElement(touser).click().perform();
	}

}
