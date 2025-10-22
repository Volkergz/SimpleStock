package DefinicionPasos.Autenticacion;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeOptions;

import DefinicionPasos.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class pasosAutenticacion {
	
	private WebDriver driver;

    public pasosAutenticacion(TestContext testContext) {
        this.driver = testContext.getDriver();
    }


	@After
	public void tearDown() throws Exception {
	if (driver != null)
	driver.quit();
	}

    //Done
    @Then("me desautentica")
    public void me_desautentica() {
        //Validar Cookie
    }
    
    @Then("me redirige a la página {string}")
    public void me_redirige_a_la_página(String expectedUrl) {
        String currentUrl = driver.getCurrentUrl();
        Assert.assertEquals(expectedUrl, currentUrl);
    }

    //Done
    @When("ingreso un nombre de usuario {string} en el campo {string}")
    public void ingreso_un_nombre_de_usuario_en_el_campo(String username, String input) {
    	driver.findElement(By.xpath(input)).sendKeys(username);
    }

    //Done
    @When("ingreso una contraseña {string} en el campo {string}")
    public void ingreso_una_contraseña_en_el_campo(String password, String input) {
    	driver.findElement(By.xpath(input)).sendKeys(password);
    }

    //Done
    @Then("el sistema muestra el resultado de autenticación {string}")
    public void el_sistema_muestra_el_resultado_de_autenticación(String expectedOutcome) {
        String errorXPath = "/html/body/div/div/form/div";
        if (expectedOutcome.equals("fallido")) {
            WebElement errorDiv = driver.findElement(By.xpath(errorXPath));
            Assert.assertTrue(errorDiv.isDisplayed());
            String errorText = errorDiv.getText();
            Assert.assertTrue(errorText.contains("Error! Usuario y/o contraseña no coinciden."));
        } else if (expectedOutcome.equals("exitoso")) {
            List<WebElement> errorElements = driver.findElements(By.xpath(errorXPath));
            Assert.assertEquals(0, errorElements.size());
        } else {
            throw new IllegalArgumentException("Resultado de autenticación inesperado: " + expectedOutcome);
        }
    }
}