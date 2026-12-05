package demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Operacoes comuns as paginas (padrao Page Object). */
abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait espera;

    protected BasePage(WebDriver driver, WebDriverWait espera) {
        this.driver = driver;
        this.espera = espera;
    }

    /** Remove o banner e o rodape do DemoQA, que podem cobrir o botao Submit. */
    protected void removerAnuncios() {
        ((JavascriptExecutor) driver).executeScript(
                "const banner = document.getElementById('fixedban'); if (banner) banner.remove();"
                        + "const rodape = document.querySelector('footer'); if (rodape) rodape.remove();");
    }

    protected void digitar(By localizador, String texto) {
        WebElement campo = espera.until(ExpectedConditions.visibilityOfElementLocated(localizador));
        campo.clear();
        campo.sendKeys(texto);
    }

    /** Rola ate o elemento e clica; se algo cobrir o botao, usa clique via JavaScript. */
    protected void clicar(By localizador) {
        WebElement elemento = espera.until(ExpectedConditions.presenceOfElementLocated(localizador));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", elemento);
        try {
            espera.until(ExpectedConditions.elementToBeClickable(localizador)).click();
        } catch (ElementClickInterceptedException | TimeoutException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", elemento);
        }
    }

    /** Pequena pausa para a aplicacao reagir antes de verificar que algo NAO apareceu. */
    protected void aguardarReacao() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
