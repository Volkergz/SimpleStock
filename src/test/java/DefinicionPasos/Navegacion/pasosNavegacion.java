package DefinicionPasos.Navegacion;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import DefinicionPasos.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class pasosNavegacion {
	
	private WebDriver driver;

    public pasosNavegacion(TestContext testContext) {
        this.driver = testContext.getDriver();
    }

	@After
	public void tearDown() throws Exception {
	if (driver != null)
	driver.quit();
	}

}