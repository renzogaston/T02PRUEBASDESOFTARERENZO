package edu.pe.cibertec.saucedemo.stepdefinitions;

import com.microsoft.playwright.Page;
import edu.pe.cibertec.saucedemo.tasks.OrdenarProductos;
import edu.pe.cibertec.saucedemo.tasks.VerificarDetalle;
import edu.pe.cibertec.saucedemo.ui.ProductosPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ProductosStepsDefinitions {

    @And("she sorts the products by {string}")
    public void ordenarProductosPorOpcionVisible(String opcionDeOrdenamientoVisible) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                OrdenarProductos.porOpcionDeOrdenamiento(opcionDeOrdenamientoVisible)
        );
    }

    @Then("the first product should have price {string}")
    public void verificarPrecioDelPrimerProductoEnLaLista(String precioEsperadoDelPrimerProducto) {
        Page paginaConListaDeProductos = paginaActualActorEnEscena();
        assertThat(paginaConListaDeProductos.locator(ProductosPage.PRECIO_PRIMER_PRODUCTO_LISTA))
                .hasText(precioEsperadoDelPrimerProducto);
    }

    @And("the last product should have price {string}")
    public void verificarPrecioUltimoProductoEnLaLista(String precioEsperadoDelUltimoProducto) {
        Page paginaConListaDeProductos = paginaActualActorEnEscena();
        assertThat(paginaConListaDeProductos.locator(ProductosPage.PRECIO_ULTIMO_PRODUCTO_LISTA))
                .hasText(precioEsperadoDelUltimoProducto);
    }

    @And("she clicks on the product {string}")
    public void abrirDetalleProductoLlamado(String nombreProducto) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                VerificarDetalle.abriendoElProductoLlamado(nombreProducto)
        );
    }

    @Then("she should see the product name {string}")
    public void verificarNombrePaginaDetalle(String nombreEsperadoDetalle) {
        Page paginaDeDetalleDelProducto = paginaActualActorEnEscena();
        assertThat(paginaDeDetalleDelProducto.locator(ProductosPage.NOMBRE_PRODUCTO_DETALLE))
                .hasText(nombreEsperadoDetalle);
    }

    @And("she should see the product price {string}")
    public void verificarPrecioPaginaDetalle(String precioEsperadoDetalle) {
        Page paginaDeDetalleDelProducto = paginaActualActorEnEscena();
        assertThat(paginaDeDetalleDelProducto.locator(ProductosPage.PRECIO_PRODUCTO_DETALLE))
                .hasText(precioEsperadoDetalle);
    }

    @And("she should see the Add to cart button")
    public void verificarBotonAgregarCarritoVisible() {
        Page paginaDeDetalleDelProducto = paginaActualActorEnEscena();
        assertThat(paginaDeDetalleDelProducto.locator
                (ProductosPage.BOTON_AGREGAR_CARRITO_DETALLE)).isVisible();
    }

    private Page paginaActualActorEnEscena() {
        return BrowseTheWebWithPlaywright.as(OnStage.theActorInTheSpotlight()).getCurrentPage();
    }
}
