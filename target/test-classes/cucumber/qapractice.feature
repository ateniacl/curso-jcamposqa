@qaPractice @regresiva @automatizado
Feature: Portal de QA practice

  @1 @TEST_101 @regresiva @automatizado
  Scenario: Validar login en QA practice con credenciales correctas
    Given ingreso a la pagina web QA practice "https://qa-practice.netlify.app/auth_ecommerce"
    And se valida visualizacion de elemento
    And se valida visualizacion de elemento por variable "Login - Shop"
#    When se ingresa correo electronico valido ""
#    And se ingresa contraseña valida ""
#    And se hace click en el boton de login
#    Then se valida que el login fue exitoso