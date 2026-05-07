package tests;

import base.TestBase;
import model.AccountData;
import org.junit.*;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginTest extends TestBase {

    private AccountData validUser;
    private AccountData invalidUser;

    @Before
    public void setUpLoginTest() {
        validUser = new AccountData(
                utils.Settings.getLogin(),
                utils.Settings.getPassword()
        );
        invalidUser = new AccountData("invalid@test.com", "WrongPassword123");

        if (app.getLogin().isLoggedIn()) {
            app.getLogin().logout();
        }
    }

    @Test
    public void loginWithValidData() {
        app.getNavigation().goToHomePage();
        app.getLogin().login(validUser);

        Assert.assertTrue("После логина не видна кнопка добавления задачи",
                app.getDriver().findElements(By.id("add-task")).size() > 0);
    }

    @Test
    public void loginWithInvalidData() {
        app.getNavigation().goToHomePage();

        app.getLogin().loginRaw(invalidUser);

        try {
            app.getWait().until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("input[type='password']")));
        } catch (Exception e) {
            Assert.fail("Неверные данные позволили войти в систему!");
        }
    }
}