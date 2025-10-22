package DefinicionPasos.Usuarios;

import org.openqa.selenium.WebDriver;

import DefinicionPasos.TestContext;
import io.cucumber.java.After;

public class pasosAgregarUsuarios {
	private WebDriver driver;

    public pasosAgregarUsuarios(TestContext testContext) {
        this.driver = testContext.getDriver();
    }


	@After
	public void tearDown() throws Exception {
	if (driver != null)
	driver.quit();
	}  	
	
	
}
