package com.ejemplo.calculadora_spring;

public class CalculadoraDescuento {
    private final ServicioAlumno servicioAlumno;

    public CalculadoraDescuento(ServicioAlumno servicioAlumno) {
        this.servicioAlumno = servicioAlumno;
    }

    public double calcularDescuento(int idAlumno) {
        Alumno alumno = servicioAlumno.obtenerAlumnoPorId(idAlumno);
        if (alumno.getPromedio() > 9.0) {
            return alumno.getPagoMensual() * 0.20;
        }
        return 0.0;
    }
}
