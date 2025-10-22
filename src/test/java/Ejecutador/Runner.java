package Ejecutador;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(
		features={
			//Autenticación
			"./src/test/resources/Features/Autenticacion/Autenticacion.feature",
			//Categorias
			"./src/test/resources/Features/Categorias/verCategorias.feature",
			//Navegación
			"./src/test/resources/Features/Navegacion/Navegacion.feature",
			//Productos
			"./src/test/resources/Features/Productos/verProductos.feature",
			//"./src/test/resources/Features/Productos/agregarProductos.feature",
			//Usuarios
			//Navegación
			"./src/test/resources/Features/Usuarios/verUsuarios.feature",
		},
		glue= {"DefinicionPasos"},
		plugin = {
		        "pretty",
		        "html:target/cucumber-reports.html",
		        "json:target/cucumber-reports.json"
	    }
)

public class Runner {
 
}
