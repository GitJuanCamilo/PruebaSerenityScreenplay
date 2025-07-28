package org.example.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;

import org.example.questions.ValidarTextoElementoQuestion;
import org.example.tasks.*;
import org.example.utils.CSVReader;

import org.openqa.selenium.WebDriver;
import net.thucydides.core.annotations.Managed;
import ui.SauceDemoPage;

import java.util.*;

import static net.serenitybdd.screenplay.GivenWhenThen.*;
import static ui.SauceDemoPage.*;

public class SuccessfulPurchase {

    @Managed
    WebDriver driver;

    private Actor usuario = Actor.named("Usuario");
    private List<Map<String, String>> testData;

    // Cargar los datos desde el CSV
    @Given("que el usuario inicia sesión y realiza una compra")
    public void que_el_usuario_inicia_sesion_y_realiza_una_compra() throws Exception {
        // Leer los datos desde el archivo CSV
        testData = CSVReader.leer("testdata/credenciales.csv");

        // Iniciar el actor con el WebDriver
        usuario.can(BrowseTheWeb.with(driver));

        // Abre la URL de SauceDemo
        givenThat(usuario).wasAbleTo(
                Open.url("https://www.saucedemo.com")
        );
    }

    // Proceso de login + compra con datos de la fila
    @When("el usuario realiza el proceso de compra con la fila {int} del archivo CSV")
    public void el_usuario_realiza_el_proceso_de_compra_con_la_fila_del_archivo(Integer fila) {
        Map<String, String> datosUsuario = testData.get(fila); // Obtener los datos para esa fila

        // Obtener las credenciales y datos de compra
        String username = datosUsuario.get("username");
        String password = datosUsuario.get("password");
        String firstname = datosUsuario.get("firstname");
        String lastname = datosUsuario.get("lastname");
        String postalcode = datosUsuario.get("postalcode");
        String product1 = datosUsuario.get("product1");
        String product2 = datosUsuario.get("product2");

        // Iniciar el flujo de compra con los datos del CSV

        usuario.attemptsTo(
                Login.withCredentials(username, password),
                AddProductsToCart.conProductos(product1, product2), // Los productos que quieres añadir
                FillOutTheForm.form(firstname, lastname, postalcode),
                FinalizePurchase.andCheckout()
        );
    }

    // Verificar la confirmación de la compra
    @Then("el usuario debería ver la confirmación de la compra")
    public void el_usuario_deberia_ver_la_confirmacion_de_la_compra() {
        usuario.should(seeThat(ValidarTextoElementoQuestion.delElemento(SauceDemoPage.CONFIRMATION)));
    }
}
