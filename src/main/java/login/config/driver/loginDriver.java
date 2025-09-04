package login.config.driver;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;


public class loginDriver {
public enum NavegadorWeb { CHROME,FIREFOX }
	
	public static WebDriver getInstancia(NavegadorWeb navegador) {
		if(navegador == NavegadorWeb.FIREFOX) {
			return getFirefoxDriver();
		}
		return getChromeDriver();
	}

	private static WebDriver getChromeDriver() {
		WebDriverManager.chromedriver().setup();
		return aplicarConfiguracionEnComun(new ChromeDriver());
	}

	private static WebDriver getFirefoxDriver() {
		WebDriverManager.firefoxdriver().setup();
		return aplicarConfiguracionEnComun(new FirefoxDriver());
	}
	
	private static WebDriver aplicarConfiguracionEnComun(WebDriver driver) {
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		return driver;
	}
}
