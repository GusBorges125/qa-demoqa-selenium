package demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

/** Pagina https://demoqa.com/automation-practice-form */
public class PracticeFormPage extends BasePage {

    private static final String URL = "https://demoqa.com/automation-practice-form";

    private final By campoPrimeiroNome = By.id("firstName");
    private final By campoSobrenome = By.id("lastName");
    private final By campoCelular = By.id("userNumber");
    private final By campoDataNascimento = By.id("dateOfBirthInput");
    private final By botaoEnviar = By.id("submit");
    private final By janelaConfirmacao = By.className("modal-content");
    private final By tituloJanela = By.id("example-modal-sizes-title-lg");
    private final By radioMasculino = By.id("gender-radio-1");

    public PracticeFormPage(WebDriver driver, WebDriverWait espera) {
        super(driver, espera);
    }

    public PracticeFormPage abrir() {
        driver.get(URL);
        espera.until(ExpectedConditions.visibilityOfElementLocated(campoPrimeiroNome));
        removerAnuncios();
        return this;
    }

    public PracticeFormPage preencherNome(String primeiroNome, String sobrenome) {
        digitar(campoPrimeiroNome, primeiroNome);
        digitar(campoSobrenome, sobrenome);
        return this;
    }

    /** Aceita "Male", "Female" ou "Other". O clique e no rotulo, pois o radio fica escondido. */
    public PracticeFormPage selecionarGenero(String genero) {
        String idDoRadio = switch (genero) {
            case "Male" -> "gender-radio-1";
            case "Female" -> "gender-radio-2";
            case "Other" -> "gender-radio-3";
            default -> throw new IllegalArgumentException("Genero invalido: " + genero);
        };
        clicar(By.cssSelector("label[for='" + idDoRadio + "']"));
        return this;
    }

    public PracticeFormPage preencherCelular(String celular) {
        digitar(campoCelular, celular);
        return this;
    }

    /** Informa a data no formato do campo, por exemplo "09 Sep 2002". */
    public PracticeFormPage informarDataNascimento(String data) {
        WebElement campo = espera.until(ExpectedConditions.elementToBeClickable(campoDataNascimento));
        campo.click();
        campo.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        campo.sendKeys(data);
        campo.sendKeys(Keys.ENTER);
        return this;
    }

    public PracticeFormPage enviar() {
        clicar(botaoEnviar);
        return this;
    }

    /** Espera a janela de confirmacao abrir e devolve o titulo dela. */
    public String aguardarTituloDaJanela() {
        return espera.until(ExpectedConditions.visibilityOfElementLocated(tituloJanela)).getText();
    }

    /** Valor da tabela da janela de confirmacao, por exemplo rotulo "Student Name". */
    public String valorNaJanela(String rotulo) {
        By valor = By.xpath("//div[contains(@class,'modal-body')]//td[normalize-space()='" + rotulo
                + "']/following-sibling::td");
        return espera.until(ExpectedConditions.visibilityOfElementLocated(valor)).getText();
    }

    public boolean janelaVisivel() {
        aguardarReacao();
        List<WebElement> janelas = driver.findElements(janelaConfirmacao);
        return !janelas.isEmpty() && janelas.get(0).isDisplayed();
    }

    public boolean primeiroNomeInvalido() {
        return invalido(campoPrimeiroNome);
    }

    public boolean sobrenomeInvalido() {
        return invalido(campoSobrenome);
    }

    public boolean celularInvalido() {
        return invalido(campoCelular);
    }

    /** O genero e obrigatorio: sem nenhuma opcao marcada, o radio fica invalido. */
    public boolean generoInvalido() {
        return invalido(radioMasculino);
    }

    private boolean invalido(By localizador) {
        WebElement elemento = driver.findElement(localizador);
        Object valido = ((JavascriptExecutor) driver).executeScript("return arguments[0].validity.valid;", elemento);
        return Boolean.FALSE.equals(valido);
    }
}
