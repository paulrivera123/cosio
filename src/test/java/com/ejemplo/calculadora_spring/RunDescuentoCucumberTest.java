package com.ejemplo.calculadora_spring;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/descuento.feature",
    glue = "com.ejemplo.calculadora_spring",
    plugin = {"pretty"}
)
public class RunDescuentoCucumberTest {
}
