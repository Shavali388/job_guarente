package day5;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Readpopupdata {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.meghanabus.in/index.html");
		driver.findElement(By.className("small_close")).click();
		driver.findElement(By.xpath("//a[text()='Manage Bookings']")).click();
		driver.findElement(By.cssSelector("button[class^='btn theme-btn' ]")).click();
	Alert popupmsg=driver.switchTo().alert();
	String msg=popupmsg.getText();
	System.out.println("popup message is: "+msg);
	Thread.sleep(2000);
	popupmsg.accept();
	driver.quit();
	}
}
	
