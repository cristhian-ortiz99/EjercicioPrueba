package login.paginaLogin;

import static org.junit.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import login.config.driver.loginDriver;
import login.config.driver.loginDriver.NavegadorWeb;
import login.paginalogin.paginaLogin;

public class paginaLoginSteps {
	WebDriver driver;
	paginaLogin login;
	
	@Before
	void configuracionInicial() {
		driver = loginDriver.getInstancia(NavegadorWeb.CHROME);
		login = new paginaLogin(driver);
	}
	
	@After
	public void liberarRecursos() {
		driver.quit();
	}
	
	@Given("El usuario navega en la pagina")
	void iniciarSesionTest() {
		login.cargarPagina();
	}
	
	@When("El usuario ingresa correo y pass")
	void ingresoCorrectoTest() {
	login.iniciarSesion("cristianortizysla123@gmail.com", "culqi123");
	}
	
	@When("El usuario ingresa correo y pass invalidos")
	void ingresoIncorrectoTest() {
	login.iniciarSesion("error@gmail.com", "culqi123");
	}
	
	@Then("El usuario ve {string} como texto")
	void logueoCorrecto(String expected) {
		assertTrue(driver.getPageSource().contains(expected));
		driver.quit();
	}
	
	@Then("El usuario ve {string} de error")
	void logueoIncorrecto(String Mensajeerror) {
		WebElement error= driver.findElement(By.xpath("//p[contains(text(),'Your email or password is incorrect!')]"));
		assertTrue(error.isDisplayed());
		driver.quit();
	}
}
