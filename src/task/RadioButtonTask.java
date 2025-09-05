package task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtonTask {

	static WebDriver driver;
	public static void main(String[] args) {
		
		 driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Create new account")).click();
		
		RadioButtonTask obj=new RadioButtonTask();
		obj.buttonname("Female");
		
		
	
	}
			
			
	public String buttonname(String bName)
	{
		
		driver.findElement(By.xpath("//label[text()='"+bName+"']/input")).click();
		return bName;
		/*
		 * if(bName.equals("Female")) { WebElement
		 * radioBtn=driver.findElement(By.xpath("(//input[@class='_8esa'])[1]"));
		 * radioBtn.click(); }
		 * 
		 * else if(bName.equals("Male")) { WebElement
		 * radioBtn=driver.findElement(By.xpath("(//input[@class='_8esa'])[2]"));
		 * radioBtn.click(); }
		 * 
		 * else if(bName.equals("Custom")) { WebElement
		 * radioBtn=driver.findElement(By.xpath("(//input[@class='_8esa'])[3]"));
		 * radioBtn.click(); }
		 */
		
	}
	

}
