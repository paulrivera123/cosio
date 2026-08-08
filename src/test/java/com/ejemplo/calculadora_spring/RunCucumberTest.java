/* Maven por sí solo no sabe qué es Cucumber ni cómo leer un archivo .feature. 
Maven solo busca clases de Java que terminen con la palabra Test (como RunCucumberTest). */

package com.ejemplo.calculadora_spring;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

/*
Al encontrar esta clase, ve la anotación @RunWith(Cucumber.class). 
Esto le dice a Maven: 
cede el control a la librería de Cucumber para que ella se encargue de ejecutar lo que sigue.
 */
@RunWith(Cucumber.class)
@CucumberOptions(
    // Cucumber buscará únicamente el feature de impuestos
    features = "src/test/resources/calculadora.feature", 
    // Cucumber buscará los pasos (steps) en este paquete
    glue = "com.ejemplo.calculadora_spring",
    plugin = {"pretty"}
)
public class RunCucumberTest {
}