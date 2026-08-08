
package com.ejemplo.calculadora_spring;

import io.cucumber.java.en.*;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraSteps {
    private ServicioDeImpuestos mockServicio = mock(ServicioDeImpuestos.class);
    private CalculadoraImpuestos calc = new CalculadoraImpuestos(mockServicio);

    private double monto;
    private double resultado;

    @Given("un monto de {double}")
    public void dadoUnMonto(double monto) { 
        this.monto = monto; //aqui se guarda el valor de 1200 que existe en el feature
    }

    @When("calculo el impuesto")
    public void cuandoCalculo() { 
        // 2. Configurar el Mock ANTES de ejecutar el cálculo
        // Simulamos que el servicio devuelve, por ejemplo, 0.16 (16%)
        when(mockServicio.obtenerTasaActual()).thenReturn(0.16);
        
        this.resultado = calc.calcular(this.monto); 
    }

    @Then("el resultado debe ser {double}")
    public void entoncesElResultado(double esperado) { 
        assertEquals(esperado, resultado, 0.001); 
    }
}