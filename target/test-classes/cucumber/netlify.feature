#utf-8
@portalNetlify @regresiva @automatizado
Feature: Portal de Netlify

  @1 @TEST_001
  Scenario: Validar login en Netlify con credenciales correctas
    Given ingreso a la pagina web Netlify "https://qa-practice.netlify.app/auth_ecommerce"
    When el usuario ingresa correo electronico valido "admin@admin.com" y una contrasena "admin123" correcta
    And hace clic en el boton de inicio de sesion
    Then el usuario es redirigido a "SHOPPING CART"
    And se cierra sesion navegador
