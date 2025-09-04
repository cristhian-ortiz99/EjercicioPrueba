package login.paginalogin;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class paginaLogin {
	private By txtEmail = By.name("email");
	private By txtPass = By.name("password");
	private By btnLogin = By.xpath("//button[@data-qa='login-button']");
	
	private WebDriver driver;
	
	public paginaLogin(WebDriver driver) {
		this.driver = driver;
	}
	
	public void cargarPagina() {
		driver.get("https://www.automationexercise.com/");
		driver.findElement(By.linkText("Signup / Login")).click();
	}
	
	public void iniciarSesion(String usuario, String clave) {
		driver.findElement(txtEmail).clear();
		driver.findElement(txtEmail).sendKeys(usuario);
		
		driver.findElement(txtPass).clear();
		driver.findElement(txtPass).sendKeys(clave);
		
		driver.findElement(btnLogin).click();
	}
	
}
