Feature: Proceso de compra desde CSV

  Scenario Outline: Login y compra con datos del CSV
    Given que el usuario inicia sesión y realiza una compra
    When el usuario realiza el proceso de compra con la fila <fila> del archivo CSV
    Then el usuario debería ver la confirmación de la compra
    Examples:
      | fila |
      | 0    |
      | 1    |