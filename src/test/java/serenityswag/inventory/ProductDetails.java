package serenityswag.inventory;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementState;

public class ProductDetails extends PageObject {
    public String productName() {
        return $("[data-test='inventory-item-name'").getText();
    }

    public WebElementState productImageWithAltValueOf(String firstItemName) {
        return $(By.cssSelector(".inventory_details_container img[alt='" + firstItemName + "']"));
    }
}

