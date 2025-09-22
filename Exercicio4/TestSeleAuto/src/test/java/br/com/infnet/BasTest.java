package br.com.infnet;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.util.HashMap;
import java.util.Map;

public class BasTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();

        // Cria um objeto de ChromeOptions
        ChromeOptions options = new ChromeOptions();

        // Cria um mapa para as preferências do navegador
        Map<String, Object> prefs = new HashMap<>();

        // Adiciona a preferência para desativar o pop-up de "Salvar endereço"
        prefs.put("profile.default_content_setting_values.geolocation", 2);
        prefs.put("profile.default_content_setting_values.notifications", 2);
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        // Define as preferências no ChromeOptions
        options.setExperimentalOption("prefs", prefs);

        // Inicializa o ChromeDriver com as opções
        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}