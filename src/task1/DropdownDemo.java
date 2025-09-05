package task1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownDemo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/LENOVO/AppData/Local/Microsoft/Windows/INetCache/IE/N3F3F7KI/RBGTECHNOLOGIES[1].HTML");
		WebElement dropdownEle= driver.findElement(By.id("country"));
		Select optnSelect=new Select(dropdownEle);
		optnSelect.selectByIndex(4);
		Thread.sleep(2000);
		optnSelect.selectByValue("usa");
		Thread.sleep(2000);
		optnSelect.selectByVisibleText("Canada");
		List<WebElement> alloptions=optnSelect.getOptions();
		for(WebElement a:alloptions)
		{
			System.out.println(a.getText());
		}
		WebElement first=optnSelect.getFirstSelectedOption();
		System.out.println(first.getText());
	}

}
