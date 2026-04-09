package co.tu360.mispruebas.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        // Directorio donde se encuentran tus archivos .feature (historias)
        features = "src/test/resources/features",
        // Paquete donde se encuentran tus Step Definitions (el código Java)
        glue = "co.tu360.mispruebas.steps",
        // Tags a ejecutar (solo ejecutaremos los escenarios marcados con @Creation)
        tags = "@Creation",
        // Plugin para generar reportes en HTML y una salida legible en la consola
        plugin = {"pretty", "html:target/cucumber-reports/report.html"},
        // Muestra los pasos que están pendientes de implementar

        // Verifica que no haya pasos sin implementación
        dryRun = false
)
public class TestRunner {
    // Esta clase se deja vacía; su función es solo contener las anotaciones de configuración de Cucumber.
}