package DefinicionPasos.Productos;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import DefinicionPasos.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.messages.types.Duration;

public class pasosVerProductos {
    
	private WebDriver driver;

    public pasosVerProductos(TestContext testContext) {
        this.driver = testContext.getDriver();
    }


	@After
	public void tearDown() throws Exception {
	if (driver != null)
	driver.quit();
	}  	
  
    //Done
    @Then("el sistema carga todos los productos")
    public void el_sistema_carga_todos_los_productos() {
    	
        // Define el XPath para el contenedor de la lista de productos
        String productListContainerXPath = "//*[@id=\"datos\"]/div[3]/div";
        // Define el XPath para los elementos individuales (productos)
        String productItemsXPath = productListContainerXPath + "/div";
        
        // Verifica que haya al menos un elemento <div> (producto) dentro del contenedor
        List<WebElement> productItems = driver.findElements(By.xpath(productItemsXPath));
        Assert.assertTrue("No hay productos en la lista", productItems.size() > 0);
        
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
    }

    //Done
    @When("presiono la casilla filtrar por código o nombre")
    public void presiono_la_casilla_filtrar_por_código_o_nombre() {
    	
    	//X-Path del input de filtro
        String filterInputXPath = "//*[@id=\"q\"]";
        
        //Precionamos el input
        driver.findElement(By.xpath(filterInputXPath)).click();
        
        //limpiamos el input
        driver.findElement(By.xpath(filterInputXPath)).clear();
        
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
    }

    //Done
    @When("escribo el nombre de un producto {string}")
    public void escribo_el_nombre_de_un_producto(String productName) {

    	//X-Path del input de filtro
        String inputFieldXPath = "//*[@id=\"q\"]";
        
        //Obtenemos el input
        WebElement inputField = driver.findElement(By.xpath(inputFieldXPath));
        inputField.clear();
        
        //Ingresamos el nombre del producto
        inputField.sendKeys(productName);

        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
    }

    //Done
    @Then("el sistema consulta los productos con en nombre {string}")
    public void el_sistema_consulta_los_productos_con_ese_nombre(String productName) {
        
        // Define el XPath para el nombre del primer producto
        String productNameXPath = "//*[@id=\"datos\"]/div[3]/div/div[1]/span[1]/strong";
        
        // Verifica que haya al menos un elemento <div> (producto) dentro del contenedor
        WebElement productNameElement = driver.findElement(By.xpath(productNameXPath));
        
        String productNameObt = productNameElement.getText().trim();
        
        Assert.assertEquals("El nombre del primer producto no coincide", productNameObt, productName);
        
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        
    }
    
  //Done
    @When("escribo el codigo de un producto {string}")
    public void escribo_el_codigo_de_un_producto(String productCode) {

    	//X-Path del input de filtro
        String inputFieldXPath = "//*[@id=\"q\"]";
        
        //Obtenemos el input
        WebElement inputField = driver.findElement(By.xpath(inputFieldXPath));
        inputField.clear();
        
        //Ingresamos el nombre del producto
        inputField.sendKeys(productCode);

        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
    }

    //Done
    @Then("el sistema consulta los productos con el codigo {string}")
    public void el_sistema_consulta_los_productos_con_ese_codigo(String productCode) {
        
        // Define el XPath para el nombre del primer producto
        String productNameXPath = "//*[@id=\"datos\"]/div[3]/div/div[1]/span[2]";
      
        // Verifica que haya al menos un elemento <div> (producto) dentro del contenedor
        WebElement productNameElement = driver.findElement(By.xpath(productNameXPath));
        
        String productCodeObt = productNameElement.getText().trim();
        
        Assert.assertEquals("El nombre del primer producto no coincide", productCodeObt, productCode);
        
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        
    }

    //Done
    @When("presiono la casilla de selección de filtrar por categoria")
    public void presiono_la_casilla_de_selección() {

    	// Define el XPath para el ComboBox Categoria
        String categoryFilterXPath = "//*[@id=\"id_categoria\"]";
        
        driver.findElement(By.xpath(categoryFilterXPath)).click();
        
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
    }

    //Done
    @When("selecciono una categoría {string}")
    public void selecciono_una_categoría(String category) {
    	
    	// Define el XPath para el elemento <select>
        String categorySelectXPath = "//*[@id=\"id_categoria\"]";
        
        // Localiza el elemento <select>
        WebElement categorySelectElement = driver.findElement(By.xpath(categorySelectXPath));
        
        // Usa la clase Select para interactuar con el dropdown
        Select categoryDropdown = new Select(categorySelectElement);
        
        // Selecciona la opción por su texto visible
        categoryDropdown.selectByVisibleText(category);
        
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
    }

    //in Process
    @Then("el sistema consulta los productos con esa categoria")
    public void el_sistema_consulta_los_productos_con_esa_categoria() {
    	
    	// Define el XPath para el contenedor de la lista de productos
        String productListContainerXPath = "//*[@id=\"datos\"]/div[3]/div";
        // Define el XPath para los elementos individuales (productos)
        String productItemsXPath = productListContainerXPath + "/div";
        
        // Verifica que haya al menos un elemento <div> (producto) dentro del contenedor
        List<WebElement> productItems = driver.findElements(By.xpath(productItemsXPath));
        Assert.assertTrue("No hay productos en la lista", productItems.size() > 0);
        
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
    }
    
}