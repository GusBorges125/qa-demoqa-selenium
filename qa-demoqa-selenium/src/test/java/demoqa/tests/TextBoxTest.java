package demoqa.tests;

import demoqa.pages.TextBoxPage;
import demoqa.support.BaseTest;
import demoqa.support.DadosTeste;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TextBoxTest extends BaseTest {

    @Test
    @DisplayName("CT01 - Text Box: preenchimento valido (fluxo positivo)")
    void ct01_textBox_preenchimentoValido() {
        String nome = DadosTeste.get("textbox.nome");
        String email = DadosTeste.get("textbox.email");
        String atual = DadosTeste.get("textbox.endereco.atual");
        String permanente = DadosTeste.get("textbox.endereco.permanente");

        System.out.println("[CT01] Preenchendo o Text Box com dados ficticios validos");
        TextBoxPage pagina = new TextBoxPage(driver, espera).abrir()
                .preencherNome(nome)
                .preencherEmail(email)
                .preencherEnderecoAtual(atual)
                .preencherEnderecoPermanente(permanente)
                .enviar();

        assertTrue(pagina.textoDaSaida("name").contains(nome), "A saida deveria exibir o nome informado");
        assertTrue(pagina.textoDaSaida("email").contains(email), "A saida deveria exibir o e-mail informado");
        assertTrue(pagina.textoDaSaida("currentAddress").contains(atual),
                "A saida deveria exibir o endereco atual informado");
        assertTrue(pagina.textoDaSaida("permanentAddress").contains(permanente),
                "A saida deveria exibir o endereco permanente informado");
        System.out.println("[CT01] OK: a area de saida exibiu os quatro valores informados");
    }

    @Test
    @DisplayName("CT02 - Text Box: e-mail invalido (validacao de dados)")
    void ct02_textBox_emailInvalido() {
        System.out.println("[CT02] Enviando o Text Box com e-mail em formato invalido");
        TextBoxPage pagina = new TextBoxPage(driver, espera).abrir()
                .preencherNome(DadosTeste.get("textbox.nome"))
                .preencherEmail(DadosTeste.get("textbox.email.invalido"))
                .enviar();

        assertTrue(pagina.emailSinalizadoComoErro(), "O campo de e-mail deveria ser sinalizado como invalido");
        assertFalse(pagina.saidaVisivel(), "Nenhuma saida deveria ser exibida com e-mail invalido");
        System.out.println("[CT02] OK: campo de e-mail sinalizado e nenhuma saida exibida");
    }
}
