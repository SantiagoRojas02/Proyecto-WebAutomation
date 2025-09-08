package com.saucedemo.automation;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class BaseTest {

    public WebDriver driver;

    @BeforeMethod
    public void setupTest() { // Parametrización del uso básico del navegador

        // Configuración para pruebas en Google Chrome
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();

        // Preferencias para desactivar Password Manager
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        // Argumentos extra para desactivar burbujas y diálogos de Chrome
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-notifications");

        // Perfil temporal para evitar configuraciones empresariales
        options.addArguments("--user-data-dir=/tmp/chrome-test-profile");
        options.addArguments("--incognito");

        // Iniciación del navegador
        driver = new ChromeDriver(options);

        // Maximizar ventana
        driver.manage().window().maximize();

        // Tiempo de espera
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);

        // Página para testing
        driver.get("https://www.saucedemo.com/");
    }



    //Metodo para cerrar el Driver del navegador
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
