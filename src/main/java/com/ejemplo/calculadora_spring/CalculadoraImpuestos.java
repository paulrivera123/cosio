package com.ejemplo.calculadora_spring;

public class CalculadoraImpuestos {
    private ServicioDeImpuestos servicio;

    // Inyectamos la dependencia a través del constructor
    public CalculadoraImpuestos(ServicioDeImpuestos servicio) {
        this.servicio = servicio;
    }

    public double calcular(double monto) {
        double tasa = servicio.obtenerTasaActual();
        return monto * (1 + tasa);
    }
}