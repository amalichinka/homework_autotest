package base;

import manager.AppManager;
import model.AccountData;
import org.junit.Before;


public class AuthBase extends TestBase {

    protected static final AccountData DEFAULT_USER =
            new AccountData(
                    utils.Settings.getLogin(),
                    utils.Settings.getPassword()
            );

    @Before
    public void setUpWithAuth() {
        app.getNavigation().goToHomePage();
        app.getLogin().login(DEFAULT_USER);
        app.getNavigation().waitForAddTask();
    }
}