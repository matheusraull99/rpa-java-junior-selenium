package com.exemplo.rpa;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;

/**
 * Bot Junior — script linear, sem framework.
 * Abre SauceDemo, faz login, lista produtos, grava em CSV.
 *
 * Por que script linear neste nível:
 *  - Permite ler de cima a baixo sem precisar entender Page Object
 *  - Forca aprender Selenium puro antes de abstrair
 */
public class RpaSauceDemo {

    private static final String URL = "https://www.saucedemo.com/";
    private static final String USER = "standard_user";
    private static final String PASS = "secret_sauce";

    public static void main(String[] args) {
        System.out.println("Abrindo SauceDemo...");
        WebDriverManager.chromedriver().setup();

        var opts = new ChromeOptions();
        opts.addArguments("--window-size=1366,768", "--lang=pt-BR");
        // Mantemos headed neste nivel pra ver o robo agir.
        WebDriver driver = new ChromeDriver(opts);

        try {
            // Espera padrao de 10s pra elementos.
            var wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            driver.get(URL);

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")))
                .sendKeys(USER);
            driver.findElement(By.id("password")).sendKeys(PASS);
            driver.findElement(By.id("login-button")).click();

            wait.until(ExpectedConditions.urlContains("/inventory.html"));
            System.out.println("Login feito como " + USER);

            // Coleta os produtos
            List<WebElement> itens = driver.findElements(By.className("inventory_item"));
            System.out.println(itens.size() + " produtos encontrados, gravando em produtos.csv");

            try (BufferedWriter w = Files.newBufferedWriter(Path.of("produtos.csv"))) {
                w.write("nome,preco\n");
                for (WebElement item : itens) {
                    var nome = item.findElement(By.className("inventory_item_name")).getText();
                    var preco = item.findElement(By.className("inventory_item_price")).getText();
                    // Escape simples de virgula no nome:
                    w.write("\"" + nome.replace("\"", "'") + "\"," + preco + "\n");
                }
            }
            System.out.println("OK");

        } catch (IOException e) {
            System.err.println("Falha gravando CSV: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Falha no bot: " + e.getMessage());
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
