Feature: Simple Stock QA - Ver Usuarios

	Scenario: Formulario de Registro de Usuario
	    Given que ya estoy autenticado
	    When accedo a la url "http://localhost/control/usuarios.php"
	    And hago click en el boton "/html/body/div[1]/div/div[1]/div/button"
	    Then el sistema abre el formulario "//*[@id=\"myModal\"]/div/div"