package com.ejemplo.calculadora_spring;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

public class CalculadoraDescuentoTest {

    @Test
    public void alumnoConPromedioMayorANueveRecibeDescuento20Porciento() {
        ServicioAlumno servicio = mock(ServicioAlumno.class);
        Alumno alumno = new Alumno("Ana", 9.5, 1000.0);
        when(servicio.obtenerAlumnoPorId(1)).thenReturn(alumno);

        CalculadoraDescuento calculadora = new CalculadoraDescuento(servicio);
        double descuento = calculadora.calcularDescuento(1);

        assertEquals(200.0, descuento, 0.001);
    }

    @Test
    public void alumnoConPromedioMenorOIgualANueveNoRecibeDescuento() {
        ServicioAlumno servicio = mock(ServicioAlumno.class);
        Alumno alumno = new Alumno("Luis", 9.0, 1000.0);
        when(servicio.obtenerAlumnoPorId(2)).thenReturn(alumno);

        CalculadoraDescuento calculadora = new CalculadoraDescuento(servicio);
        double descuento = calculadora.calcularDescuento(2);

        assertEquals(0.0, descuento, 0.001);
    }
}
