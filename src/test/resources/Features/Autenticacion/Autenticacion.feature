Feature: Simple Stock QA - Autentificación

	Scenario Outline: Inicio de sesión con credenciales
		Given accedo a la url "http://localhost/control/login.php"
		When ingreso un nombre de usuario "<user>" en el campo "/html/body/div[1]/div/form/input[1]"
		And ingreso una contraseña "<password>" en el campo "/html/body/div[1]/div/form/input[2]"
		And hago click en el boton "//*[@id=\"submit\"]"
		Then el sistema muestra el resultado de autenticación "<expectedOutcome>"
		And redirige a "<expectedUrl>"
		Examples:
		| user   | password | expectedOutcome | expectedUrl                        |
		| admin  | admin    | exitoso         | http://localhost/control/stock.php |
		| admin  | wrong    | fallido         | http://localhost/control/login.php |
	
	Scenario: Autenticación - Cerrar sesión
		Given que ya estoy autenticado
		And accedo a la url "http://localhost/control/stock.php"
		When hago click en el boton "//*[@id=\"bs-example-navbar-collapse-1\"]/ul[2]/li/a"
		#Problema: No sabemos como validar la sesión (Cookies)
		Then me desautentica
		And redirige a "http://localhost/control/login.php?logout"