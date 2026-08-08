package com.ejemplo.calculadora_spring;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DescuentoSteps {
    private ServicioAlumno servicioAlumno = mock(ServicioAlumno.class);
    private CalculadoraDescuento calculadora;
    private Alumno alumno;
    private double descuento;

    @Given("un alumno con promedio {double}")
    public void unAlumnoConPromedio(double promedio) {
        this.alumno = new Alumno("Alumno", promedio, 1000.0);
        this.calculadora = new CalculadoraDescuento(servicioAlumno);
    }

    @When("se calcula el descuento")
    public void seCalculaElDescuento() {
        when(servicioAlumno.obtenerAlumnoPorId(1)).thenReturn(alumno);
        this.descuento = calculadora.calcularDescuento(1);
    }

    @Then("el alumno debe recibir un descuento del {double}%")
    public void elAlumnoDebeRecibirUnDescuentoDel(double porcentajeEsperado) {
        double descuentoEsperado = 1000.0 * (porcentajeEsperado / 100.0);
        assertEquals(descuentoEsperado, descuento, 0.001);
    }

    @Then("el alumno no debe recibir descuento")
    public void elAlumnoNoDebeRecibirDescuento() {
        assertEquals(0.0, descuento, 0.001);
    }
}
