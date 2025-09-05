package day7;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class OrangeHRM {

	public static void main(String[] args) throws InterruptedException {

	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	Thread.sleep(6000);
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
	driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	driver.findElement(By.xpath("(//a[@class='oxd-main-menu-item'])[2]")).click();
	WebElement element= driver.findElement(By.xpath("(//div[@class='oxd-select-text--after'])[4]"));
	Select dropdown=new Select(element);
	List<WebElement> a=dropdown.getOptions();
	for (WebElement webElement : a) {
		
		System.out.println(webElement.getText());
		
	}
	
	}

}
//xpath("//input[@name='username']")