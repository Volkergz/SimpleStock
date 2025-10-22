package DefinicionPasos.General;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import DefinicionPasos.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class pasosGenerales {
    
	private WebDriver driver;
    private TestContext testContext;

    public pasosGenerales(TestContext testContext) {
        this.testContext = testContext;
        this.driver = testContext.getDriver();
    }

    @Before
    public void setUp() {
        // Configuración ya está en TestContext
    }

    @After
    public void tearDown() {
        testContext.quitDriver();
    }

	
	//Done
    @Given("que ya estoy autenticado")
    public void que_ya_estoy_autenticado() {
    	driver.get("http://localhost/control/login.php");
        driver.findElement(By.xpath("/html/body/div[1]/div/form/input[1]")).sendKeys("admin");
        driver.findElement(By.xpath("/html/body/div[1]/div/form/input[2]")).sendKeys("admin");
        driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
    }
    
    @Given("no estoy en la url {string}")
	public void no_estoy_en_la_url(String url) {
		//Logica para la negación de algo
		/*
		String currentUrl = driver.getCurrentUrl();
        Assert.assertNotSame(url, currentUrl);
		*/
	}
    
    //Done
    @When("accedo a la url {string}")
    public void accedo_a_la_url(String url) {
        
        driver.get(url);
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
    }
    
    //Done
    @When("hago click en el boton {string}")
    public void hago_click_en_el_boton(String button) {
    	driver.findElement(By.xpath(button)).click();
    	driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
    }
    
    //Done
    @Then("redirige a {string}")
    public void redirige_a(String expectedUrl) {
        String currentUrl = driver.getCurrentUrl();
        Assert.assertEquals(expectedUrl, currentUrl);
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
    }
    
    //Done
    @When("escribo en el campo {string} el valor {string}")
    public void escribo_en_input_el_nombre(String input, String name){
    	driver.findElement(By.xpath(input)).clear();
    	driver.findElement(By.xpath(input)).sendKeys(name);
    	driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
    }
    
    //Done
    @Then("el sistema abre el formulario {string}")
    public void el_sistema_abre_el_formulario(String modal) {
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement formulario = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(modal)));

        Assert.assertTrue("Verificación fallida: El formulario fue localizado pero no está visible.", formulario.isDisplayed());
    }
}