Feature: Autenticación de usuarios en la aplicación web EZTest

  Como usuario, quiero poder iniciar sesión en la aplicación
  para acceder a mis funcionalidades.

  Scenario: Inicio de sesión exitoso con credenciales válidas
    Given que estoy en la página de inicio de sesión
    When ingreso el usuario "testuser" y la contraseña "password123"
    And hago clic en el botón de iniciar sesión
    Then debería ver el mensaje de bienvenida "¡Bienvenido, testuser!"

  Scenario: Inicio de sesión fallido con credenciales inválidas
    Given que estoy en la página de inicio de sesión
    When ingreso el usuario "invaliduser" y la contraseña "wrongpassword"
    And hago clic en el botón de iniciar sesión
    Then debería ver el mensaje de error "Credenciales inválidas"