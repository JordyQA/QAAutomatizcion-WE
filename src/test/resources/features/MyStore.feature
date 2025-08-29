
@testAll
Feature: Product - Store

  @testEscenario1
  Scenario Outline:Validación del precio de un producto
    Given estoy en la página de la tienda
    And voy a la pantalla de login desde el home
    And me logueo con mi usuario "<usuario>" y clave "<contraseña>"
    When navego a la categoria "Clothes" y subcategoria "Men"
    And agrego 2 unidades del primer producto al carrito
    Then valido en el popup la confirmación del producto agregado
    And valido en el popup que el monto total sea calculado correctamente
    When finalizo la compra
    Then valido el titulo de la pagina del carrito
    And vuelvo a validar el calculo de precios en el carrito

   Examples:
   |usuario|contraseña|
   |a.jordyquispe@seoane.edu.pe|jeanpieR22|
   |a.jordyquispe@seoane.edu.pe|jeanpier22|
   |javier@gmail.com           |1234345   |



