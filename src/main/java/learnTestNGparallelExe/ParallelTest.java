package learnTestNGparallelExe;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParallelTest {

	private static ThreadLocal<RemoteWebDriver> rwd = new ThreadLocal<RemoteWebDriver>();

	public RemoteWebDriver getDriver() {
		return rwd.get();
	}

	@Test
	@Parameters("browser")
	public void openBrowser(String browserName) {
		try {
			if (browserName.equalsIgnoreCase("chrome")) {
				rwd.set(new ChromeDriver());
			} else if (browserName.equalsIgnoreCase("edge")) {
				rwd.set(new EdgeDriver());
			}

			getDriver().manage().window().maximize();
			getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			getDriver().get("https://www.google.com");
			System.out.println("Title in " + browserName + ": " + getDriver().getTitle());
		} finally {
			if(getDriver() != null) {
				getDriver().quit();

			};
		}

	}
}