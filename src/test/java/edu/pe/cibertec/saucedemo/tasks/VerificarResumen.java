package edu.pe.cibertec.saucedemo.tasks;

import com.microsoft.playwright.Page;
import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class VerificarResumen implements Performable {

    private final String totalItemsEsperadoResumen;

    private VerificarResumen(String totalItemsEsperadoResumen) {
        this.totalItemsEsperadoResumen = totalItemsEsperadoResumen;
    }
    public static VerificarResumen conTotalDeItemsIgualA(String totalDeItemsEsperado) {
        return new VerificarResumen(totalDeItemsEsperado);
    }
    @Override
    public <T extends Actor> void performAs(T actorRevisaResumen) {
        Page paginaResumenOrden = BrowseTheWebWithPlaywright
                .as(actorRevisaResumen).getCurrentPage();
        assertThat(paginaResumenOrden.locator
                (CheckoutPage.TOTAL_ITEMS_RESUMEN))
                .containsText(totalItemsEsperadoResumen);
    }
}
