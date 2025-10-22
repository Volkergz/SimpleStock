Feature: Simple Stock QA - Ver Categorias

	Scenario: Consultar todas las Categorias
	    Given que ya estoy autenticado
	    When accedo a la url "http://localhost/control/categorias.php"
	    Then el sistema carga todas las categorias
    
	Scenario Outline: Consultar todos los productos por nombre
	    Given que ya estoy autenticado
	    And accedo a la url "http://localhost/control/categorias.php"
	    When escribo en el campo "//*[@id=\"q\"]" el valor "<category>"
	    Then el sistema consulta las categorias con el nombre "<category>"
	    Examples:
	      | category	   |
	      | Accesorios     |