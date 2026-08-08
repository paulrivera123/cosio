package com.ejemplo.calculadora_spring;

public class Alumno {
   // private String nombre;
    private double promedio;
    private double pagoMensual;

    public Alumno(String nombre, double promedio, double pagoMensual) {
     //   this.nombre = nombre;
        this.promedio = promedio;
        this.pagoMensual = pagoMensual;
    }

    public double getPromedio() {
        return promedio;
    }

    public double getPagoMensual() {
        return pagoMensual;
    }
}
