package task;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBoxTask2 {
	

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://faculty.washington.edu/chudler/java/boxes.html");
		List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@type='checkbox']"));
		int size=checkboxes.size();
		for(int a=0;a<size;a++)
		{
			if(a%2==0)
			//WebElement check= driver.findElement(By.xpath("//input[@type='checkbox']["+a+"]"));
			//check. click();
			checkboxes.get(a).click();
		}
		//driver.quit();
	}

	

}
