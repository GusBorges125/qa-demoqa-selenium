package demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/** Pagina https://demoqa.com/text-box */
public class TextBoxPage extends BasePage {

    private static final String URL = "https://demoqa.com/text-box";

    private final By campoNome = By.id("userName");
    private final By campoEmail = By.id("userEmail");
    private final By campoEnderecoAtual = By.id("currentAddress");
    private final By campoEnderecoPermanente = By.id("permanentAddress");
    private final By botaoEnviar = By.id("submit");
    private final By areaSaida = By.id("output");

    public TextBoxPage(WebDriver driver, WebDriverWait espera) {
        super(driver, espera);
    }

    public TextBoxPage abrir() {
        driver.get(URL);
        espera.until(ExpectedConditions.visibilityOfElementLocated(campoNome));
        removerAnuncios();
        return this;
    }

    public TextBoxPage preencherNome(String nome) {
        digitar(campoNome, nome);
        return this;
    }

    public TextBoxPage preencherEmail(String email) {
        digitar(campoEmail, email);
        return this;
    }

    public TextBoxPage preencherEnderecoAtual(String endereco) {
        digitar(campoEnderecoAtual, endereco);
        return this;
    }

    public TextBoxPage preencherEnderecoPermanente(String endereco) {
        digitar(campoEnderecoPermanente, endereco);
        return this;
    }

    public TextBoxPage enviar() {
        clicar(botaoEnviar);
        return this;
    }

    /** Texto de um campo da area de saida: "name", "email", "currentAddress" ou "permanentAddress". */
    public String textoDaSaida(String campo) {
        return espera.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#output #" + campo))).getText();
    }

    public boolean saidaVisivel() {
        aguardarReacao();
        return !driver.findElements(areaSaida).isEmpty() && driver.findElement(areaSaida).isDisplayed();
    }

    /** Verdadeiro se o campo de e-mail recebeu a marcacao de erro (borda vermelha). */
    public boolean emailSinalizadoComoErro() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3)).until(d -> {
                String classes = d.findElement(campoEmail).getAttribute("class");
                return classes != null && classes.contains("field-error");
            });
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
