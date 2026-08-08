
package com.ejemplo.calculadora_spring;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class CalculadoraImpuestosTest {

    @Mock
    private ServicioDeImpuestos mockServicio;

    private CalculadoraImpuestos calc;

    @BeforeEach
    public void setUp() {
        calc = new CalculadoraImpuestos(mockServicio);
    }

    @Test
    public void testCalcularConMock() {
        when(mockServicio.obtenerTasaActual()).thenReturn(0.16);
        double resultado = calc.calcular(100.0);
        assertEquals(116.0, resultado, 0.001);
    }

    @Test
    public void testErrorEnServicio() {
        when(mockServicio.obtenerTasaActual()).thenThrow(new RuntimeException("API caída"));
        assertThrows(RuntimeException.class, () -> calc.calcular(100.0));
    }
}
