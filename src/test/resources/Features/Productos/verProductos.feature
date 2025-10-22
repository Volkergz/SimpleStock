Feature: Simple Stock QA - Ver Productos

  Scenario: Consultar todos los productos
    Given que ya estoy autenticado
    When accedo a la url "http://localhost/control/stock.php"
    Then el sistema carga todos los productos

  Scenario Outline: Consultar todos los productos por nombre
    Given que ya estoy autenticado
    And accedo a la url "http://localhost/control/stock.php"
    When presiono la casilla filtrar por código o nombre
    And escribo el nombre de un producto "<productName>"
    Then el sistema consulta los productos con en nombre "<productName>"
    Examples:
      | productName |
      | Martillo    |
      
  Scenario Outline: Consultar todos los productos por codigo
    Given que ya estoy autenticado
    And accedo a la url "http://localhost/control/stock.php"
    When presiono la casilla filtrar por código o nombre
    And escribo el codigo de un producto "<productCode>"
    Then el sistema consulta los productos con el codigo "<productCode>"
    Examples:
      | productCode |
      | M001	    |
      
	Scenario Outline: Consultar todos los productos por categoría
	    Given que ya estoy autenticado
	    And accedo a la url "http://localhost/control/stock.php"
	    When presiono la casilla de selección de filtrar por categoria
	    And selecciono una categoría "<category>"
	    Then el sistema consulta los productos con esa categoria
	    Examples:
		| category       |
		| Herramientas   |

# Problema Identificado: Es dificil determinar la pagina en la que estamos posicionados

#  Scenario: Ver siguiente página de productos
#    Given que ya estoy autenticado
#    And estoy en la página de inventario
#    When presiono el botón "Next >"
#    Then el sistema muestra la siguiente página de productos

#  Scenario: Ver anterior página de productos
#    Given que ya estoy autenticado
#    And estoy en la página de inventario
#    When presiono el botón "< Prev"
#    Then el sistema muestra la anterior página de productos
