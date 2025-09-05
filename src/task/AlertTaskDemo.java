package task;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AlertTaskDemo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/LENOVO/AppData/Local/Microsoft/Windows/INetCache/IE/N3F3F7KI/AlertsPractice[1].html");
		Alert popup = driver.switchTo().alert();
		popup.accept();
		WebElement name = driver.findElement(By.id("name"));
		name.sendKeys("shaikshavali");
		WebElement date = driver.findElement(By.id("date"));
		date.sendKeys("10-06-2026");
		WebElement ticketType = driver.findElement(By.id("ticketType"));
		Select ticket = new Select(ticketType);
		ticket.selectByIndex(1);
		WebElement submit = driver.findElement(By.xpath("//button[text()='Book Now']"));
		submit.click();
		// Thread.sleep(2000);
		String msg1 = popup.getText();
		System.out.println(msg1);
		popup.sendKeys("7893624232");
		Thread.sleep(2000);
		popup.accept();
		// Thread.sleep(2000);
		String msg2 = popup.getText();
		System.out.println(msg2);
		popup.accept();
		// Thread.sleep(2000);
		String msg3 = popup.getText();
		System.out.println(msg3);
		popup.accept();
		// Thread.sleep(2000);
		String msg4 = popup.getText();
		System.out.println(msg4);
		popup.accept();
		// Thread.sleep(2000);
		String msg5 = popup.getText();
		System.out.println(msg5);
		popup.accept();
		Thread.sleep(4000);

		String msg6 = popup.getText();
		System.out.println(msg6);
		popup.accept();
	}

}
