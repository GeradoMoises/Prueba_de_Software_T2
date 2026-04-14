package edu.pe.cibertec.saucedemo.ui;

import net.serenitybdd.screenplay.playwright.Target;

public class CarritoPage {

    public static final String ADD_TO_CART_BTN = "[data-test='add-to-cart-%s']";
    public static final String REMOVE_BTN = "[data-test='remove-%s']";
    public static final String CART_BADGE = "[data-test='shopping-cart-badge']";
    public static final String CART_ITEM_NAME = "[data-test='inventory-item-name']";
    public static final String SHOPPING_CART_LINK = "[data-test='shopping-cart-link']";

    public static String formatId(String productName) {
        return productName.toLowerCase().replace(" ", "-");
    }
}
