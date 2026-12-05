package demoqa.support;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

/** Le a massa de dados ficticia do arquivo dados-teste.properties. */
public final class DadosTeste {

    private static final Properties DADOS = new Properties();

    static {
        try (InputStream entrada = DadosTeste.class.getResourceAsStream("/dados-teste.properties");
             InputStreamReader leitor = new InputStreamReader(entrada, StandardCharsets.UTF_8)) {
            DADOS.load(leitor);
        } catch (Exception e) {
            throw new IllegalStateException("Nao foi possivel carregar dados-teste.properties", e);
        }
    }

    private DadosTeste() {
    }

    public static String get(String chave) {
        String valor = DADOS.getProperty(chave);
        if (valor == null) {
            throw new IllegalArgumentException("Chave ausente na massa de dados: " + chave);
        }
        return valor;
    }
}
