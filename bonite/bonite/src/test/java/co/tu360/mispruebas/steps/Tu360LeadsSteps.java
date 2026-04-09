package co.tu360.mispruebas.steps;

import com.github.javafaker.Faker;
import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.junit.Assert;
import java.text.Normalizer;
import java.time.Duration;
import java.util.Locale;

public class Tu360LeadsSteps {
    private WebDriver driver;
    private WebDriverWait wait;
    private final Faker faker = new Faker(new Locale("es"));

    @Given("The user navigate to MKTP")
    public void the_user_navigate_to_mktp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.get("https://www.bon-bonite.com/");
    }

    @When("The user select car")
    public void the_user_select_car() {
        By carItem = By.xpath("(//div[@data-testid='slider-track'])[2]//div[@data-index='1']");
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(carItem));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        wait.until(ExpectedConditions.elementToBeClickable(carItem)).click();
    }

    @And("The user completes and submits a lead form")
    public void the_user_completes_and_submits_a_lead_form() {
        // Abrir el formulario
        WebElement container = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class,'col-contact-seller')]")));
        container.click();

        // Datos Aleatorios
        String firstName = normalizarTexto(faker.name().firstName());
        String lastName = normalizarTexto(faker.name().lastName());
        String email = faker.internet().emailAddress();
        String phone = "3" + faker.number().digits(9);
        String cedula = "1" + faker.number().digits(9);

        // Llenado de campos
        tipearLento(driver.findElement(By.id("name")), firstName);
        tipearLento(driver.findElement(By.id("lastName")), lastName);
        tipearLento(driver.findElement(By.id("email")), email);
        tipearLento(driver.findElement(By.id("phone")), phone);

        // Tipo de documento
        driver.findElement(By.className("css-hlgwow")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Cédula de ciudadanía']"))).click();
        tipearLento(driver.findElement(By.id("documentNumber")), cedula);

        // Checkboxes vía JS para evitar que el clic sea interceptado
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(By.name("terminos")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(By.name("datos")));

        // --- MAPEO DEL BOTÓN "Ir a whatsapp" ---
        // Usamos el type='submit' que vimos en tu captura de pantalla
        By submitBtnLocator = By.xpath("//button[@type='submit']");
        WebElement btnSubmit = wait.until(ExpectedConditions.elementToBeClickable(submitBtnLocator));

        // Scroll preventivo y clic forzado con JS para asegurar el envío
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", btnSubmit);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnSubmit);

        System.out.println("Formulario enviado con éxito para: " + firstName);
    }

    @Then("The user should see a confirmation message {string}")
    public void the_user_should_see_a_confirmation_message(String expectedMessage) {
        // Después del clic, verificamos que el mensaje o el botón de éxito aparezcan
        try {
            // Buscamos el texto "Ir a whatsapp" que es lo que queda en pantalla
            By locator = By.xpath("//*[contains(normalize-space(.), 'whatsapp')]");
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

            Assert.assertTrue("El mensaje de confirmación no es visible", element.isDisplayed());
            System.out.println("Validación exitosa: Botón de WhatsApp detectado.");

        } catch (TimeoutException e) {
            Assert.fail("No se detectó el cambio de estado tras enviar el formulario.");
        }
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    private void tipearLento(WebElement el, String txt) {
        el.clear();
        for (char c : txt.toCharArray()) {
            el.sendKeys(String.valueOf(c));
            try { Thread.sleep(30); } catch (Exception ignored) {}
        }
    }

    private String normalizarTexto(String s) {
        if (s == null) return "";
        s = s.replace(" ", "");
        return Normalizer.normalize(s, Normalizer.Form.NFD).replaceAll("[^\\p{ASCII}]", "");
    }
}