package myday1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestngDemo1 {
	static WebDriver driver;

	@Test(priority = 4)
	void loginpage() {
		// driver=new ChromeDriver();
		// driver.get("https://www.saucedemo.com/");
		// driver.manage().window().maximize();
		driver.navigate().refresh();
		String username = "standard_user";
		String password = "secret_sauce";
		WebElement euserElement = driver.findElement(By.id("user-name"));

		WebElement passwordElement = driver.findElement(By.id("password"));
		WebElement submitButton = driver.findElement(By.id("login-button"));

		euserElement.sendKeys(username);

		passwordElement.sendKeys(password);

		submitButton.click();
		// driver.quit();

	}

	@Test(priority = 1)
	void verification() {

		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		WebElement euserElement = driver.findElement(By.id("user-name"));
		WebElement passwordElement = driver.findElement(By.id("password"));
		WebElement submitButton = driver.findElement(By.id("login-button"));
		String user = euserElement.getAttribute("placeholder");
		String password = passwordElement.getAttribute("placeholder");
		String but_text = submitButton.getAttribute("value");
		System.out.println("####verification of placeholders and button name in login page####");
		System.out.print("placeholder of username input box=" + user + "\nplaceholder of password input box=" + password
				+ "\nplaceholder of submit button= " + but_text + "\n");

	}

	@Test(priority = 2)
	void usererrormsg() {
		System.out.println("###verification of error mesages in loginpage###");
		String username = "standard_user";
		WebElement euserElement = driver.findElement(By.id("user-name"));
		euserElement.sendKeys(username);
		WebElement submitButton = driver.findElement(By.id("login-button"));
		submitButton.click();
		WebElement passerorr = driver.findElement(By.xpath("//div[@class='error-message-container error']"));
		String errormsg = passerorr.getText();
		// System.out.println("error message for required password is ="+errormsg);
		String actualerrormsg = "Epic sadface: Password is required";
		if (errormsg.equals(actualerrormsg)) {
			System.out.println("Reached expected pasword error message");
		} else {
			System.out.println("Not reached expected pasword error message");
		}

		driver.navigate().refresh();
		String password = "secret_sauce";
		WebElement passwordElement = driver.findElement(By.id("password"));
		WebElement submitButton2 = driver.findElement(By.id("login-button"));
		passwordElement.sendKeys(password);
		submitButton2.click();
		WebElement usererorr = driver.findElement(By.xpath("//div[@class='error-message-container error']"));
		String errormsg2 = usererorr.getText();
		// System.out.println("error message for required username is ="+errormsg2);
		String actualerrormsg2 = "Epic sadface: Username is required";
		if (errormsg2.equals(actualerrormsg2)) {
			System.out.println("Reached expected username error message");
		} else {
			System.out.println("Not reached expected username error message");
		}
	}

	// @Test(priority =3)
	void pwderrormsg() {

		driver.navigate().refresh();
		String password = "secret_sauce";
		WebElement passwordElement = driver.findElement(By.id("password"));
		passwordElement.sendKeys(password);
		WebElement submitButton = driver.findElement(By.id("login-button"));
		submitButton.click();
		WebElement passerorr = driver.findElement(By.xpath("//div[@class='error-message-container error']"));
		String errormsg = passerorr.getText();
		System.out.println("error message for required username is =" + errormsg);

	}

	@Test(priority = 5)
	void productpageUrl() {
		System.out.println("###verification of productpage URL###");
		String productpage = driver.getCurrentUrl();
		String expectedpage = "https://www.saucedemo.com/inventory.html";
		if (productpage.equals(expectedpage)) {
			System.out.println("Reached the expectation URL");
		} else {
			System.out.println("Expectation not reached URL");
		}
	}

	@Test(priority = 6)
	void productPageVerification() {
		System.out.println("###product page verification###");
		String actulalogoText = driver.findElement(By.className("app_logo")).getText();
		String expectedlogoText = "Swag Labs";
		if (actulalogoText.equals(expectedlogoText)) {
			System.out.println("Reached the expectation Logo text");
		} else {
			System.out.println("Expectation not reached Logo text");
		}

		WebElement cartimg = driver.findElement(By.className("shopping_cart_link"));
		boolean actualcartImg = cartimg.isDisplayed();
		if (!actualcartImg) {
			System.out.println("Expectation not reached Logo image");
		} else {
			System.out.println("Expectation reached for Logo image");
		}
		WebElement minuimg = driver.findElement(By.className("bm-icon"));
		boolean actualminuImg = minuimg.isDisplayed();
		if (!actualminuImg) {
			System.out.println("Expectation not reached for minu image");
		} else {
			System.out.println("Expectation reached for minu image");
		}
		driver.quit();
	}

}
