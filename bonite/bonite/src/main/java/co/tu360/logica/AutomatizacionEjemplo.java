package co.tu360.logica;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class AutomatizacionEjemplo {

    public static void main(String[] args) {

        // 1. Configura el driver (descarga si es necesario e inicia el servidor)
        // ESTA LÍNEA REEMPLAZA A LA VENTANA DE CMD ABIERTA MANUALMENTE.
        WebDriverManager.chromedriver().setup();

        // 2. Lanza el navegador
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://movilidadtu360.bancolombia.com/");
            System.out.println("El navegador se ha abierto correctamente. Título: " + driver.getTitle());
            Thread.sleep(3000); // Espera 3 segundos para que lo puedas ver

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 3. Cierra el navegador y el proceso del driver.
            driver.quit();
        }
    }
}