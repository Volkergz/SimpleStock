Feature: Simple Stock QA - Ver Usuarios

	Scenario: Consultar todos los Usuarios
	    Given que ya estoy autenticado
	    When accedo a la url "http://localhost/control/usuarios.php"
	    Then el sistema carga todos los usuarios
    
	Scenario Outline: Consultar todos los usuarios por nombre
	    Given que ya estoy autenticado
	    And accedo a la url "http://localhost/control/usuarios.php"
	    When escribo en el campo "//*[@id=\"q\"]" el valor "<name>"
	    Then el sistema consulta los usuarios con el nombre "<name>"
	    Examples:
	      | name	    |
	      | Duoc UC     |