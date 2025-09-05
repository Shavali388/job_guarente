package task;



import java.util.List;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class DropDownTask {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.meghanabus.in/index.html");
		//driver.findElement(By.className("small_close")).click();
		WebElement dropdown = driver
				.findElement(By.cssSelector("input[class='ant-select-selection-search-input'][id='rc_select_0']"));
		dropdown.click();
		List<WebElement> cities=driver.findElements(By.xpath("//*[@id='search-origin']/div[2]/div/div[2]/div[1]/div/div/*"));
		for(WebElement a:cities)
		{
			System.out.println(a.getText());
		}
		
	}

}
