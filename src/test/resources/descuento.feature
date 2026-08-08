Feature: Aplicar descuento por promedio alto
  Scenario: Alumno con promedio mayor a 9 recibe descuento
    Given un alumno con promedio 9.5
    When se calcula el descuento
    Then el alumno debe recibir un descuento del 20%

  Scenario: Alumno con promedio menor o igual a 9 no recibe descuento
    Given un alumno con promedio 9.0
    When se calcula el descuento
    Then el alumno no debe recibir descuento
