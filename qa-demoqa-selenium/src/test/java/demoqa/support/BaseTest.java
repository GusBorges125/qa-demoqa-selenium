package demoqa.support;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

/**
 * Classe base dos testes: abre o navegador antes de cada teste e, ao final,
 * salva uma captura de tela em evidencias/ (mesmo se o teste falhar).
 * Para rodar sem abrir a janela: mvn test -Dheadless=true
 */
public abstract class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait espera;

    @BeforeEach
    void iniciarNavegador() {
        ChromeOptions opcoes = new ChromeOptions();
        opcoes.addArguments("--window-size=1366,900");
        if (Boolean.getBoolean("headless")) {
            opcoes.addArguments("--headless=new");
        }
        driver = new ChromeDriver(opcoes); // o Selenium Manager baixa o driver automaticamente
        espera = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    void finalizarNavegador(TestInfo info) {
        try {
            registrarEvidencia(info.getTestMethod().map(m -> m.getName()).orElse("teste"));
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }

    private void registrarEvidencia(String nomeDoTeste) {
        try {
            File origem = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path destino = Path.of("evidencias", nomeDoTeste + ".png");
            Files.createDirectories(destino.getParent());
            Files.copy(origem.toPath(), destino, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("[EVIDENCIA] Captura salva em: " + destino);
        } catch (Exception e) {
            System.out.println("[EVIDENCIA] Falha ao salvar a captura: " + e.getMessage());
        }
    }
}
