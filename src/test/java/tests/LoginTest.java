package tests;

import base.TestBase;
import model.AccountData;
import org.junit.Test;

public class LoginTest extends TestBase {

    @Test
    public void loginTest() {
        AccountData user = new AccountData("kremenamalia17@mail.ru", "TestParol");

        app.getNavigation().goToHomePage();
        app.getLogin().login(user);
    }
}