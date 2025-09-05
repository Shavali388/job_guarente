package day1;


import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class Browser_launch extends ChromeDriver {

		public static void main(String[] args) {

		ChromeDriver chrome = new Browser_launch();
		chrome.get("https://www.google.com");

		// OperaDriver opera=new OperaDriver();
		FirefoxDriver firefox = new FirefoxDriver();
		firefox.get("https://www.google.com");
		InternetExplorerDriver ie = new InternetExplorerDriver();
		ie.get("https://www.google.com");
		EdgeDriver edge = new EdgeDriver();
		edge.get("https://www.google.com");

	}

}
