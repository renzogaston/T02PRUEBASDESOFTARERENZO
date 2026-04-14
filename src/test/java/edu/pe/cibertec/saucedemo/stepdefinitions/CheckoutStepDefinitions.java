package edu.pe.cibertec.saucedemo.stepdefinitions;

import com.microsoft.playwright.Page;
import edu.pe.cibertec.saucedemo.tasks.CompletarCheckout;
import edu.pe.cibertec.saucedemo.tasks.VerificarResumen;
import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;
import net.serenitybdd.screenplay.playwright.interactions.Click;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CheckoutStepDefinitions {

    @And("she proceeds to checkout with first name {string}, last name {string} and postal code {string}")
    public void procederAlCheckoutConDatosDeCompra(String primerNombreComprador, String apellidoDelComprador, String codigoPostalDelComprador) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                CompletarCheckout.PrimerNombre(primerNombreComprador)
                        .Apellido(apellidoDelComprador)
                        .CodigoPostal(codigoPostalDelComprador)
        );
    }
    @And("she verifies the order summary shows item total {string}")
    public void verificarTotalDeItemsEnElResumenDeLaOrden(String totalItemsEsperado) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                VerificarResumen.conTotalDeItemsIgualA(totalItemsEsperado)
        );
    }
    @And("she completes the order")
    public void finalizarLaOrdenDeCompra() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(Target.the("boton finalizar orden")
                        .locatedBy(CheckoutPage.BOTON_FINISH_ORDEN))
        );
    }
    @Then("she should see the confirmation message {string}")
    public void verificarMensajeDeConfirmacionDeOrden(String mensajeEsperadoConfirmacion) {
        Page paginaDeOrdenCompletada = paginaActualDelActorEnEscena();
        assertThat(paginaDeOrdenCompletada.locator
                (CheckoutPage.MENSAJE_CONFIRM_ORDEN))
                .hasText(mensajeEsperadoConfirmacion);
    }
    @And("the checkout form should remain visible")
    public void verificarQueElFormularioDeCheckoutSigueVisible() {
        Page paginaConFormularioDeCheckout = paginaActualDelActorEnEscena();
        assertThat(paginaConFormularioDeCheckout.locator
                (CheckoutPage.CONTENEDOR_FORM_CHECKOUT))
                .isVisible();
    }
    private Page paginaActualDelActorEnEscena() {
        return BrowseTheWebWithPlaywright.as
                (OnStage.theActorInTheSpotlight()).getCurrentPage();
    }
}
