# Testes automatizados no DemoQA com Selenium WebDriver (Java)

Projeto individual da disciplina **Garantia da Qualidade de Software (QA) e Ética Profissional**, do curso de Ciência da Computação do Centro Universitário Una.

**Autor:** Gustavo Borges de Almeida

## Sobre o projeto

O projeto automatiza testes de interface em duas páginas da aplicação pública de demonstração **DemoQA** (https://demoqa.com): o formulário **Text Box** e o formulário **Practice Form**. Os testes verificam fluxos válidos e inválidos, e o foco está em duas preocupações que discuti na análise ética da disciplina: o uso de dados fictícios (proteção de dados pessoais, LGPD) e a validação de entradas inválidas.

## Ferramenta utilizada

- **Selenium WebDriver 4** (Java), que controla o navegador Chrome
- **JUnit 5**, que organiza e executa os testes
- **Maven**, que gerencia as dependências
- Padrão **Page Object**: cada página do site tem uma classe própria, separando o "como interagir" do "o que verificar"

## Cenários automatizados

| ID | Página | Descrição | Tipo na atividade |
| --- | --- | --- | --- |
| CT01 | Text Box | Preenchimento válido; a saída deve exibir os quatro valores | Positivo |
| CT02 | Text Box | E-mail em formato inválido; o campo deve ser sinalizado e nenhuma saída exibida | Validação de dados |
| CT03 | Practice Form | Cadastro válido; a janela de confirmação deve exibir os dados | Positivo |
| CT04 | Practice Form | Envio sem campos obrigatórios; a janela não abre e os campos obrigatórios ficam sinalizados | Negativo |

## Massa de dados fictícia

Os dados ficam em `src/test/resources/dados-teste.properties` e são todos fictícios: nome de personagem, e-mails do domínio reservado `example.com` e telefone inventado. **Nenhum dado pessoal real, senha ou informação confidencial é usado.**

## Estrutura de pastas

```
qa-demoqa-selenium/
├── pom.xml                         dependências e configuração do Maven
├── README.md
├── evidencias/                     capturas de tela e log da execução
└── src/test/
    ├── java/demoqa/
    │   ├── pages/                  classes Page Object (TextBoxPage, PracticeFormPage)
    │   ├── support/                BaseTest (navegador e capturas) e DadosTeste (massa de dados)
    │   └── tests/                  TextBoxTest e PracticeFormTest
    └── resources/
        └── dados-teste.properties  massa de dados fictícia
```

## Como executar

**Requisitos:** JDK 17 ou superior, navegador Google Chrome e conexão com a internet (o Selenium baixa o driver do Chrome automaticamente).

- **Pelo IntelliJ:** abra a pasta como projeto Maven, clique com o botão direito em `src/test/java` e escolha *Run All Tests*.
- **Pelo terminal (com Maven instalado):** `mvn test`
- **Sem abrir a janela do navegador:** `mvn test -Dheadless=true`

## Evidências

A cada teste, uma captura de tela é salva em `evidencias/` com o nome do teste (por exemplo, `ct03_practiceForm_cadastroValido.png`). O log da execução fica no arquivo `evidencias/log-execucao.txt`.
