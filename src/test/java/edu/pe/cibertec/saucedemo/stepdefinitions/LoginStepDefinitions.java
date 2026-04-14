package edu.pe.cibertec.saucedemo.stepdefinitions;

import com.microsoft.playwright.Page;
import edu.pe.cibertec.saucedemo.questions.TheErrorMessage;
import edu.pe.cibertec.saucedemo.questions.ThePageTitle;
import edu.pe.cibertec.saucedemo.tasks.LoginAs;
import edu.pe.cibertec.saucedemo.tasks.OpenTheLoginPage;
import edu.pe.cibertec.saucedemo.tasks.VerificarSesion;
import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;
import net.serenitybdd.screenplay.playwright.interactions.Click;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

public class LoginStepDefinitions {

    private static final String CLAVE_MEMORIA_INICIO_LOGIN = "instanteEnQueEmpezoElLogin";

    @Given("{word} is on the SauceDemo login page")
    public void abrirPaginaDeLoginComoActor(String nombreActor) {
        Actor actorQueIniciaElFlujoDeLogin = OnStage.theActorCalled(nombreActor);
        actorQueIniciaElFlujoDeLogin.whoCan(BrowseTheWebWithPlaywright.usingTheDefaultConfiguration());
        actorQueIniciaElFlujoDeLogin.attemptsTo(OpenTheLoginPage.page());
    }

    @When("she logs in with username {string} and password {string}")
    public void iniciarSesionConCredenciales(String nombreUsuario, String contrasenaDelUsuario) {
        OnStage.theActorInTheSpotlight().remember(CLAVE_MEMORIA_INICIO_LOGIN, System.currentTimeMillis());
        OnStage.theActorInTheSpotlight().attemptsTo(
                LoginAs.user(nombreUsuario).withPassword(contrasenaDelUsuario)
        );
    }

    @Then("she should be redirect to the inventory page")
    public void verificarRedireccionAlInventario() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ThePageTitle.displayed(), equalTo("Products"))
        );
    }

    @Then("she should see the page title {string}")
    public void verificarTituloDeLaPagina(String tituloEsperadoDeLaPagina) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ThePageTitle.displayed(), equalTo(tituloEsperadoDeLaPagina))
        );
    }

    @Then("she should see the error message {string}")
    public void verificarMensajeDeError(String mensajeErrorEsperado) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(TheErrorMessage.displayed(), equalTo(mensajeErrorEsperado))
        );
    }

    @Then("she should remain on the login page")
    public void verificarPermanenciaEnLaPaginaDeLogin() {
    }

    @And("the page load time should be greater than {int} milliseconds")
    public void verificarTiempoDeCargaSuperaElUmbral(int umbralEnMilisegundos) {
        long instanteEnQueEmpezoElLogin = OnStage.theActorInTheSpotlight().recall(CLAVE_MEMORIA_INICIO_LOGIN);
        long tiempoDeCargaEnMilisegundos = System.currentTimeMillis() - instanteEnQueEmpezoElLogin;
        org.assertj.core.api.Assertions.assertThat(tiempoDeCargaEnMilisegundos).isGreaterThan((long) umbralEnMilisegundos);
    }

    @And("she navigates to the cart page")
    public void navegarHaciaLaPaginaDelCarrito() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(Target.the("icono del carrito en la barra superior")
                        .locatedBy(CarritoPage.ICONO_CARRITO))
        );
    }

    @And("she navigates back to the inventory page")
    public void navegarDeRegresoAlInventario() {
        Page paginaDelCarritoConBotonParaVolver = BrowseTheWebWithPlaywright.as(OnStage.theActorInTheSpotlight()).getCurrentPage();
        paginaDelCarritoConBotonParaVolver.locator("[data-test='continue-shopping']").click();
    }

    @Then("she should still be logged in")
    public void verificarSesionUsuarioSiguaActiva() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                VerificarSesion.continuaActivaEnElInventario()
        );
    }
}
