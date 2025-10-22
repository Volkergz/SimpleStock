package DefinicionPasos.Categorias;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import DefinicionPasos.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.en.Then;

public class pasosVerCategorias {
	private WebDriver driver;

    public pasosVerCategorias(TestContext testContext) {
        this.driver = testContext.getDriver();
    }


	@After
	public void tearDown() throws Exception {
	if (driver != null)
	driver.quit();
	}  	
	
	//Done
	@Then("el sistema carga todas las categorias")
	public void el_sistema_carga_todas_las_categorias() {
		
		// Define el XPath para el contenedor de la lista de Categorias
        String productListContainerXPath = "/html/body/div[1]/div/div[2]/div[4]/div/table/tbody";
        // Define el XPath para los elementos individuales (Categorias)
        String productItemsXPath = productListContainerXPath + "/tr";
        
        // Verifica que haya al menos un elemento <tr> (categoria) dentro del contenedor
        List<WebElement> productItems = driver.findElements(By.xpath(productItemsXPath));
        Assert.assertTrue("No hay productos en la lista", productItems.size() > 0);
        
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
	}
	
	//Done
	@Then("el sistema consulta las categorias con el nombre {string}")
	public void el_sistema_consulta_las_categorias_con_el_nombre(String name) {
		// Define el XPath para el nombre de la primera categoria
        String productNameXPath = "/html/body/div[1]/div/div[2]/div[4]/div/table/tbody/tr[2]/td[1]";
        
        // Verifica que haya al menos un elemento <tr> (categoria) dentro del contenedor
        WebElement productNameElement = driver.findElement(By.xpath(productNameXPath));
        
        String productNameObt = productNameElement.getText().trim();
        
        Assert.assertEquals("El nombre del primer producto no coincide", productNameObt, name);
        
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
	}
}
