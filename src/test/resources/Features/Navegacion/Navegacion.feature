Feature: Simple Stock QA - Navegacion
	
	Scenario Outline: Navegar a una sección
		Given que ya estoy autenticado
		And no estoy en la url "<seccion>"
		When hago click en el boton "<botonXpath>"
		Then redirige a "<url>"
		Examples:
		| seccion    | botonXpath                                              | url                             		 |
		| Inventario | //*[@id=\"bs-example-navbar-collapse-1\"]/ul[1]/li[1]/a | http://localhost/control/stock.php      |
		| categorías | //*[@id=\"bs-example-navbar-collapse-1\"]/ul[1]/li[2]/a | http://localhost/control/categorias.php |
		| usuarios   | //*[@id=\"bs-example-navbar-collapse-1\"]/ul[1]/li[3]/a | http://localhost/control/usuarios.php   |
	
# Problema: No sabemos como verificar la paginación de las paginas
	
#	Scenario Outline: Paginación de productos
#		Given que ya estoy autenticado
#		And estoy en la página "http://localhost/stock.php"
#		When Presiono el boton "<botonXpath>"
#		Then el sistema Muestra la <direccion> pagina de productos en "//*[@id="datos"]/div[3]"
#		Examples:
#		| botonXpath                                      | direccion  |
#		| //*[@id="datos"]/div[3]/div/div[3]/div/ul/li[3]/span/a | siguiente |
#		| //*[@id="datos"]/div[3]/div/div[3]/div/ul/li[1]/span/a | anterior |