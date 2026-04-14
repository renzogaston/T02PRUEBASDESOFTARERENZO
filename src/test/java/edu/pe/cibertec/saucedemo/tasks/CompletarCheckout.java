package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.Click;
import net.serenitybdd.screenplay.playwright.interactions.Enter;

public class CompletarCheckout {

    private final String primerNombreComprador;
    private final String apellidoComprador;
    private final String codigoPostalComprador;

    private CompletarCheckout(String primerNombreDelComprador, String apellidoDelComprador, String codigoPostalDelComprador) {
        this.primerNombreComprador = primerNombreDelComprador;
        this.apellidoComprador = apellidoDelComprador;
        this.codigoPostalComprador = codigoPostalDelComprador;
    }

    public static CompletarCheckout PrimerNombre(String primerNombreDelComprador) {
        return new CompletarCheckout(primerNombreDelComprador, "", "");
    }

    public CompletarCheckout Apellido(String apellidoDelComprador) {
        return new CompletarCheckout(this.primerNombreComprador, apellidoDelComprador,
                this.codigoPostalComprador);
    }

    public Performable CodigoPostal(String codigoPostalDelComprador) {
        CompletarCheckout datosDeCompra = new CompletarCheckout
                (this.primerNombreComprador, this.apellidoComprador, codigoPostalDelComprador);
        return datosDeCompra.iniciarProcesoDeCheckoutYLlenarFormulario();
    }

    private Performable iniciarProcesoDeCheckoutYLlenarFormulario() {
        return Task.where("{0} completa el checkout con primer nombre '" + primerNombreComprador + "'"
                        + ", apellido '" + apellidoComprador + "' y codigo postal '" + codigoPostalComprador + "'",
                Click.on(Target.the("icono del carrito en la barra superior")
                        .locatedBy(CarritoPage.ICONO_CARRITO)),
                Click.on(Target.the("boton ir al checkout desde el carrito")
                        .locatedBy(CheckoutPage.BOTON_CHECKOUT_CARRITO)),
                Enter.theValue(primerNombreComprador)
                        .into(Target.the("campo primer nombre del comprador")
                                .locatedBy(CheckoutPage.CAMPO_PRIMER_NOMBRE_COMPRADOR)),
                Enter.theValue(apellidoComprador)
                        .into(Target.the("campo apellido del comprador")
                                .locatedBy(CheckoutPage.CAMPO_APELLIDO_COMPRADOR)),
                Enter.theValue(codigoPostalComprador)
                        .into(Target.the("campo codigo postal del comprador")
                                .locatedBy(CheckoutPage.CAMPO_COD_POSTAL_COMPRADOR)),
                Click.on(Target.the("boton continuar al resumen de la orden")
                        .locatedBy(CheckoutPage.BOTON_CONTINUAR_RESUMEN))
        );
    }
}
