# RPA Java — Nível Junior (Selenium WebDriver)

Primeiro projeto de RPA em Java. **Script linear, sem framework**, sem Page Object, sem testes — o objetivo é dominar os fundamentos:

- Subir o Chrome controlado via Selenium WebDriver
- Fazer login num site real (SauceDemo, público)
- Esperar elementos aparecerem com `WebDriverWait`
- Ler dados de uma tabela e gravar em arquivo CSV
- Tratar erros básicos com `try/catch`

## O que esse nível mostra

| Habilidade | Como aparece no código |
|---|---|
| Sintaxe Java moderna | Uso de `var`, `List.of()`, streams |
| Maven básico | `pom.xml` simples com Selenium + WebDriverManager |
| Selenium 4 básico | `findElement`, `WebDriverWait`, `By.id`, `By.cssSelector` |
| Espera correta | **Nunca** usar `Thread.sleep` em ações — só `WebDriverWait` |
| I/O simples | Escrever CSV com `BufferedWriter` |
| Console logging | `System.out.println` (suficiente neste nível) |

## O que esse nível **não** tem (proposital)

- Page Object Pattern (vem no projeto Pleno)
- SLF4J / Logback (suficiente o `System.out` num bot pequeno)
- Tratamento de exception customizado
- Testes unitários
- Headless mode configurável por env (sempre headed pra ver o robô agir)

Esses elementos são adicionados conforme o nível sobe.

## Stack

- Java 21 LTS
- Selenium 4.20+
- WebDriverManager 5.8 (resolve `chromedriver` automaticamente)
- Maven 3.9

## Como rodar

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.exemplo.rpa.RpaSauceDemo"

# Saída esperada:
# Abrindo SauceDemo...
# Login feito como standard_user
# 6 produtos encontrados, gravando em produtos.csv
# OK
```

## Arquivo único principal

```
src/main/java/com/exemplo/rpa/RpaSauceDemo.java
```

Sim, **um arquivo só** com tudo. No nível Junior, isso é OK — você vai refatorar no projeto Pleno.

## Próximo passo na trilha

Quando você dominar esse, vá pro projeto **Pleno** (`rpa-java-pleno-framework`) — lá o mesmo bot é reescrito com Page Object Pattern, logger profissional e testes JUnit.
