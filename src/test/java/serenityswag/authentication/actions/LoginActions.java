package serenityswag.authentication.actions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.steps.UIInteractionSteps;
import serenityswag.authentication.User;

public class LoginActions extends UIInteractionSteps {

    @Step("Log in as {0.description}")
    public void as(User user) {

        //driver.get("https://www.saucedemo.com/");
        openUrl("https://www.saucedemo.com/");

        // login with user
//        driver.findElement(By.cssSelector("[data-test='username']")).sendKeys("standard_user");
//        driver.findElement(By.cssSelector("[data-test='password']")).sendKeys("secret_sauce");
//        driver.findElement(By.cssSelector("[data-test='login-button']")).click();

        // all this is the same
        //$("[data-test='username']").sendKeys(user.getUsername());
        //find(By.id("user-name")).sendKeys(user.getUsername());
        //find("#user-name")
        $(LoginForm.USER_NAME).sendKeys(user.getUsername());

        //$("[data-test='password']").sendKeys(user.getPassword());
        //find(By.id("password")).sendKeys(user.getPassword());
        $(LoginForm.PASSWORD).sendKeys(user.getPassword());

//        $("[data-test='login-button']").click();
        //find(By.id("login-button")).click();
        $(LoginForm.LOGIN_BUTTON).click();

    }
}
