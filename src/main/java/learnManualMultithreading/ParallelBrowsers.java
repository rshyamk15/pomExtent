package learnManualMultithreading;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class ParallelBrowsers {

	public static RemoteWebDriver driver;

	public static void main(String[] args) {

		System.out.println("lead added this line");
		String browser = "fox";

		switch (browser) {
		case "chrome" :
			ChromeOptions op = new ChromeOptions();
			op.addArguments("--start-maximized"); op.addArguments("--disable-notifications");
			driver = new ChromeDriver(op);
			break;
		case "edge" :
			driver = new EdgeDriver();
			driver.manage().window().maximize();
			break;
		case "fox" :
			driver = new FirefoxDriver();
			driver.manage().window().maximize();
		}
		
		driver.get("https://www.google.com");
		System.out.println(driver.getTitle());
		driver.quit();
	}
}