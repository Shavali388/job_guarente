package day4;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class DropdownDemo {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("http://demo.guru99.com/test/newtours/reservation.php");
		//WebElement month=driver.findElement(By.xpath("//select[@name='toMonth']"));
		//Select dropdown=new Select(month);
		//dropdown.selectByVisibleText("April");
		//dropdown.selectByIndex(5);//june
		//dropdown.selectByValue("5");//may
		String dvalue=driver.findElement(By.xpath("//select[@name='toMonth']//option[6]")).getText();
		System.out.println(dvalue);
		
	}
	

}
