package task1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IframeDemo {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/LENOVO/AppData/Local/Microsoft/Windows/INetCache/IE/N3F3F7KI/RBGTECHNOLOGIES[1].HTML");
		
	}

}
