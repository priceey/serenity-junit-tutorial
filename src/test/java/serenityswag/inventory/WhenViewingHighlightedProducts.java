package serenityswag.inventory;

import net.serenitybdd.annotations.Steps;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import serenityswag.authentication.User;
import serenityswag.authentication.actions.LoginActions;

import java.util.List;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

@ExtendWith(SerenityJUnit5Extension.class)
public class WhenViewingHighlightedProducts {

    @Steps
    LoginActions loginActions;

    @Steps
    ViewProductDetailsActions viewProductDetails;

    ProductList projectList;

    ProductDetails productDetailsPage;

    @Test
    public void shouldDisplayHighlightedProductsOnTheWelcomePage() {

        loginActions.as(User.STANDARD_USER);

        List<String> productOnDisplayList = projectList.titles();

        assertThat(productOnDisplayList).hasSize(6)
                .contains("Sauce Labs Backpack");
    }

//    @Test
//    public void highlightedProductsShouldDisplayTheCorrespondingImages() {
//        loginActions.as(User.STANDARD_USER);
//
//        List<String> productOnDisplayList = projectList.titles();
//
//        SoftAssertions softly = new SoftAssertions();
//        productOnDisplayList.forEach(
//                productName -> softly.assertThat(productList.im)
//        );
//    }

    @Test
    public void shouldDisplayCorrectProductDetailsPage() {

        loginActions.as(User.STANDARD_USER);

        String firstItemName = projectList.titles().get(0);

        //projectList.openProductDetailsForFirstItemName(firstItemName);
        viewProductDetails.forProductWithName(firstItemName);

        Serenity.reportThat("The product name should be correctly displayed.",
                ()-> assertThat(productDetailsPage.productName()).isEqualTo(firstItemName));

        Serenity.reportThat("The product image should be correctly displayed.",
                ()-> productDetailsPage.productImageWithAltValueOf(firstItemName).isVisible());

    }
}
