package edu.pe.cibertec.saucedemo.stepdefinitions;

import com.microsoft.playwright.Page;
import edu.pe.cibertec.saucedemo.tasks.AgregarAlCarrito;
import edu.pe.cibertec.saucedemo.tasks.EliminarDelCarrito;
import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;
import net.serenitybdd.screenplay.playwright.interactions.Click;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CarritoStepDefinitions {

    @And("she adds the product {string} to the cart")
    public void agregarProductoAlCarrito(String nombreDelProducto) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarAlCarrito.elProductoLlamado(nombreDelProducto)
        );
    }

    @And("she removes the product {string} from the cart")
    public void removerProductoDelCarrito(String nombreDelProducto) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                EliminarDelCarrito.elProductoLlamado(nombreDelProducto)
        );
    }

    @Then("the cart icon should display {string}")
    public void verificarContadorDeItemsEnElIconoDelCarrito(String cantidadEsperadaEnElContador) {
        Page paginaConIconoDelCarrito = paginaActualDelActorEnEscena();
        assertThat(paginaConIconoDelCarrito.locator(CarritoPage.CONTADOR_ITEMS_ICONO_CARRITO))
                .hasText(cantidadEsperadaEnElContador);
    }

    @And("the cart should contain {string} and {string}")
    public void verificarQueElCarritoContieneAmbosProductos(String nombrePrimerProducto, String nombreDelSegundoProducto) {
        navegarHaciaLaPaginaDelCarrito();
        Page paginaDelCarritoConItems = paginaActualDelActorEnEscena();
        assertThat(paginaDelCarritoConItems.locator(CarritoPage.itemDelCarritoConNombre(nombrePrimerProducto)))
                .isVisible();
        assertThat(paginaDelCarritoConItems.locator(CarritoPage.itemDelCarritoConNombre(nombreDelSegundoProducto)))
                .isVisible();
    }

    @And("the cart should only contain {string}")
    public void verificarQueElCarritoContieneSolamenteEseProducto(String nombreDelUnicoProductoEsperado) {
        navegarHaciaLaPaginaDelCarrito();
        Page paginaDelCarritoConUnSoloItem = paginaActualDelActorEnEscena();
        assertThat(paginaDelCarritoConUnSoloItem.locator
                (CarritoPage.NOMBRE_ITEM_LISTA_CARRITO))
                .hasCount(1);
        assertThat(paginaDelCarritoConUnSoloItem.locator
                (CarritoPage.NOMBRE_ITEM_LISTA_CARRITO))
                .hasText(nombreDelUnicoProductoEsperado);
    }

    private void navegarHaciaLaPaginaDelCarrito() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(Target.the("icono del carrito en la barra superior")
                        .locatedBy(CarritoPage.ICONO_CARRITO))
        );
    }

    private Page paginaActualDelActorEnEscena() {
        return BrowseTheWebWithPlaywright.as(OnStage.theActorInTheSpotlight()).getCurrentPage();
    }
}
