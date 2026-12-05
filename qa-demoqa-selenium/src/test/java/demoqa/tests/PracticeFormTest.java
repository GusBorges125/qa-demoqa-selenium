package demoqa.tests;

import demoqa.pages.PracticeFormPage;
import demoqa.support.BaseTest;
import demoqa.support.DadosTeste;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PracticeFormTest extends BaseTest {

    @Test
    @DisplayName("CT03 - Practice Form: cadastro valido (fluxo positivo)")
    void ct03_practiceForm_cadastroValido() {
        String primeiroNome = DadosTeste.get("form.primeiro.nome");
        String sobrenome = DadosTeste.get("form.sobrenome");
        String genero = DadosTeste.get("form.genero");
        String celular = DadosTeste.get("form.celular");

        System.out.println("[CT03] Preenchendo o Practice Form com dados ficticios validos");
        PracticeFormPage pagina = new PracticeFormPage(driver, espera).abrir()
                .preencherNome(primeiroNome, sobrenome)
                .selecionarGenero(genero)
                .preencherCelular(celular)
                .informarDataNascimento(DadosTeste.get("form.data.nascimento"))
                .enviar();

        assertEquals("Thanks for submitting the form", pagina.aguardarTituloDaJanela());
        assertEquals(primeiroNome + " " + sobrenome, pagina.valorNaJanela("Student Name"));
        assertEquals(genero, pagina.valorNaJanela("Gender"));
        assertEquals(celular, pagina.valorNaJanela("Mobile"));
        assertTrue(pagina.valorNaJanela("Date of Birth").contains(DadosTeste.get("form.data.nascimento.exibida")),
                "A janela deveria exibir a data de nascimento informada");
        System.out.println("[CT03] OK: janela de confirmacao exibiu os dados informados");
    }

    @Test
    @DisplayName("CT04 - Practice Form: envio sem campos obrigatorios (fluxo negativo)")
    void ct04_practiceForm_envioSemObrigatorios() {
        System.out.println("[CT04] Enviando o Practice Form totalmente vazio");
        PracticeFormPage pagina = new PracticeFormPage(driver, espera).abrir().enviar();

        assertFalse(pagina.janelaVisivel(), "A janela de confirmacao nao deveria abrir com o formulario vazio");
        assertTrue(pagina.primeiroNomeInvalido(), "First Name deveria ser sinalizado como obrigatorio");
        assertTrue(pagina.sobrenomeInvalido(), "Last Name deveria ser sinalizado como obrigatorio");
        assertTrue(pagina.generoInvalido(), "Gender deveria ser sinalizado como obrigatorio");
        assertTrue(pagina.celularInvalido(), "Mobile deveria ser sinalizado como obrigatorio");
        System.out.println("[CT04] OK: envio bloqueado e campos obrigatorios sinalizados");
    }
}
