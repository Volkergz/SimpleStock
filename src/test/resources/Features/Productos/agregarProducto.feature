Feature: Simple Stock QA - Agregar Productos

  Scenario: Formulario de registro de producto
    Given que ya estoy autenticado
    And estoy en la página de inventario
    When presiono el botón agregar
    Then el sistema abre un formulario de registro de producto

#  Scenario Outline: Añadir un producto con datos válidos
#    Given que estoy en el formulario de registro de producto
#    When ingreso un código que no existe en el sistema "<codigo>"
#    And ingreso un nombre válido "<nombre>"
#    And selecciono una categoría existente "<categoria>"
#    And ingreso un precio válido "<precio>"
#    And ingreso un stock válido "<stock>"
#    Then el sistema registra el nuevo producto
#    And muestra un mensaje de confirmación
#    Examples:
#      | codigo | nombre           | categoria    | precio | stock |
#      | 1001   | Laptop Nueva     | Accesorios   | 999.99 | 10    |
#      | 1002   | Taladro Eléctrico| Herramientas | 149.99 | 5     |

#  Scenario Outline: Añadir un producto con un código ya registrado
#    Given que estoy en el formulario de registro de producto
#    When ingreso un código que ya existe en el sistema "<codigo_existente>"
#    And ingreso un nombre válido "<nombre>"
#    And selecciono una categoría existente "<categoria>"
#    And ingreso un precio válido "<precio>"
#    And ingreso un stock válido "<stock>"
#    Then el sistema muestra un mensaje de error
#    Examples:
#      | codigo_existente | nombre           | categoria    | precio | stock |
#      | 1000             | Laptop Duplicada | Accesorios   | 999.99 | 10    |
#      | 2000             | Martillo Usado   | Herramientas | 49.99  | 8     |

#  Scenario Outline: Añadir un producto con un campo vacío
#    Given que estoy en el formulario de registro de producto
#    When ingreso un código que no existe en el sistema "<codigo>"
#    And ingreso un nombre "<nombre>"
#    And selecciono una categoría "<categoria>"
#    And ingreso un precio "<precio>"
#    And ingreso un stock "<stock>"
#    Then el sistema muestra un mensaje de error
#    Examples:
#      | codigo | nombre       | categoria  | precio | stock |
#      | 1003   |              | Accesorios | 599.99 | 5     | # Nombre vacío
#      | 1004   | Teclado      |            | 89.99  | 3     | # Categoría vacía
#      | 1005   | Mouse        | Accesorios |        | 7     | # Precio vacío
#      | 1006   | Monitor      | Accesorios | 299.99 |       | # Stock vacío

#  Scenario Outline: Añadir un producto con precio negativo
#    Given que estoy en el formulario de registro de producto
#    When ingreso un código que no existe en el sistema "<codigo>"
#    And ingreso un nombre válido "<nombre>"
#    And selecciono una categoría existente "<categoria>"
#    And ingreso un precio negativo "<precio>"
#    And ingreso un stock válido "<stock>"
#    Then el sistema muestra un mensaje de error
#    Examples:
#      | codigo | nombre       | categoria    | precio  | stock |
#      | 1007   | Impresora    | Accesorios   | -199.99 | 4     |
#      | 1008   | Destornillador| Herramientas | -29.99  | 6     |

#  Scenario Outline: Añadir un producto con precio en cero
#    Given que estoy en el formulario de registro de producto
#    When ingreso un código que no existe en el sistema "<codigo>"
#    And ingreso un nombre válido "<nombre>"
#    And selecciono una categoría existente "<categoria>"
#    And ingreso un precio de cero "<precio>"
#    And ingreso un stock válido "<stock>"
#    Then el sistema muestra un mensaje de error
#    Examples:
#      | codigo | nombre       | categoria    | precio | stock |
#      | 1009   | Teclado USB  | Accesorios   | 0.00   | 5     |
#      | 1010   | Martillo     | Herramientas | 0.00   | 3     |

#  Scenario Outline: Añadir un producto con stock negativo
#    Given que estoy en el formulario de registro de producto
#    When ingreso un código que no existe en el sistema "<codigo>"
#    And ingreso un nombre válido "<nombre>"
#    And selecciono una categoría existente "<categoria>"
#    And ingreso un precio válido "<precio>"
#    And ingreso un stock negativo "<stock>"
#    Then el sistema muestra un mensaje de error
#    Examples:
#      | codigo | nombre       | categoria    | precio | stock |
#      | 1011   | Monitor LED  | Accesorios   | 299.99 | -5    |
#      | 1012   | Sierra       | Herramientas | 79.99  | -2    |

#  Scenario Outline: Añadir un producto con stock en cero
#    Given que estoy en el formulario de registro de producto
#    When ingreso un código que no existe en el sistema "<codigo>"
#    And ingreso un nombre válido "<nombre>"
#    And selecciono una categoría existente "<categoria>"
#    And ingreso un precio válido "<precio>"
#    And ingreso un stock de cero "<stock>"
#    Then el sistema registra el nuevo producto con stock cero
#    Examples:
#      | codigo | nombre       | categoria    | precio | stock |
#      | 1013   | Ratón Óptico | Accesorios   | 29.99  | 0     |
#      | 1014   | Llave Inglesa| Herramientas | 19.99  | 0     |