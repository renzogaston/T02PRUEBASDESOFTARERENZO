package edu.pe.cibertec.saucedemo.tasks;

import com.microsoft.playwright.Page;
import edu.pe.cibertec.saucedemo.ui.ProductosPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class VerificarSesion implements Performable {

    private static final String SELECTOR_MENU_ROPA_SESION = "#react-burger-menu-btn";
    private static final String TITULO_PAGINA_INVENTARIO = "[data-test='title']";
    private static final String TEXTO_TITULO_SESION_ACTIVA = "Products";

    public static VerificarSesion continuaActivaEnElInventario() {
        return new VerificarSesion();
    }

    @Override
    public <T extends Actor> void performAs(T actorQueValidaSuSesion) {
        Page paginaDeInventarioLuegoDeNavegar = BrowseTheWebWithPlaywright.as(actorQueValidaSuSesion).getCurrentPage();
        assertThat(paginaDeInventarioLuegoDeNavegar.locator(SELECTOR_MENU_ROPA_SESION))
                .isVisible();
        assertThat(paginaDeInventarioLuegoDeNavegar.locator(TITULO_PAGINA_INVENTARIO))
                .containsText(TEXTO_TITULO_SESION_ACTIVA);
    }
}
