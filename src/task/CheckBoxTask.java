package task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBoxTask {
	static WebDriver driver;

	public static void main(String[] args) {
driver=new ChromeDriver();
		driver.get("https://faculty.washington.edu/chudler/java/boxes.html");
		CheckBoxTask obj = new CheckBoxTask();
		
		obj.checkboxIndex(4);

	}

	public int checkboxIndex(int i) {
		driver.findElement(By.xpath("//input[@type='checkbox'][" + i + "]")).click();
		return i;
	}

}
