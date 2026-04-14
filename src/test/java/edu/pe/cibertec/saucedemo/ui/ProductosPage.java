package edu.pe.cibertec.saucedemo.ui;

public class ProductosPage {

    public static final String SELECTOR_ORDENAMIENTO = "[data-test='product-sort-container']";
    public static final String PRECIO_PRIMER_PRODUCTO_LISTA = "[data-test='inventory-item']:first-child [data-test='inventory-item-price']";
    public static final String PRECIO_ULTIMO_PRODUCTO_LISTA = "[data-test='inventory-item']:last-child [data-test='inventory-item-price']";
    public static final String NOMBRE_PRODUCTO_DETALLE = "[data-test='inventory-item-name']";
    public static final String PRECIO_PRODUCTO_DETALLE = "[data-test='inventory-item-price']";
    public static final String BOTON_AGREGAR_CARRITO_DETALLE = "#add-to-cart";

    public static String enlaceDelProductoConNombre(String nombreDelProducto) {
        return "text=" + nombreDelProducto;
    }
    private ProductosPage() {

    }
}
