package task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IframeTask {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/LENOVO/AppData/Local/Microsoft/Windows/INetCache/IE/I6FI5OJ6/taskoniframe[1].html");
		driver.manage().window().maximize();
		WebElement frame=driver.findElement(By.id("frame2"));
		driver.switchTo().frame(frame);
		String name=driver.findElement(By.xpath("//table[@id='employeeTable']/tbody/tr[2]/td[2]")).getText();
		System.out.println("name in the table"+name);
		driver.switchTo().defaultContent();
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@id='nameInput']")).sendKeys(name);
		driver.switchTo().defaultContent();
		driver.switchTo().frame(2);
		driver.switchTo().frame("innerFrame");
		String innermsg=driver.findElement(By.xpath("//p[text()='This is nested iframe content.']")).getText();
		System.out.println("inner frame msg :"+innermsg);
		driver.switchTo().parentFrame();
		String parenttxt=driver.findElement(By.xpath("//h3[text()='Outer Iframe']")).getText();
	    System.out.println("parent frame text :"+parenttxt);
	}

}
