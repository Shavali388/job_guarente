package task1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertDemo {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/LENOVO/AppData/Local/Microsoft/Windows/INetCache/IE/N3F3F7KI/RBGTECHNOLOGIES[1].HTML");
		WebElement butElement= driver.findElement(By.xpath("//button[@type='button']"));
		butElement.click();
		Alert butAlert=driver.switchTo().alert();
		String alertText=butAlert.getText();
		System.out.println("Alertbox text is: "+alertText);
		butAlert.accept();
		driver.quit();

	}

}
