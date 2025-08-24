package org.example.eztest.steps;

import org.example.eztest.hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class StepsLogin {

    private WebDriver driver;

    public StepsLogin() {
        this.driver = Hooks.driver;
    }

    @Given("que estoy en la página de inicio de sesión")
    public void irAPaginaLogin() {
        driver.get("http://ejemplo.com/login");
    }

    @When("ingreso el usuario {string} y la contraseña {string}")
    public void ingresarCredenciales(String username, String password) {
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
    }

    @When("hago clic en el botón de iniciar sesión")
    public void hacerClicEnLogin() {
        driver.findElement(By.id("loginButton")).click();
    }

    @Then("debería ver el mensaje de bienvenida {string}")
    public void verificarMensajeBienvenida(String mensaje) {
        Assertions.assertTrue(driver.findElement(By.id("welcomeMessage")).getText().contains(mensaje));
    }

    @Then("debería ver el mensaje de error {string}")
    public void verificarMensajeError(String mensaje) {
        Assertions.assertEquals(mensaje, driver.findElement(By.id("errorMessage")).getText());
    }
}