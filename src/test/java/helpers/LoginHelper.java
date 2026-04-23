package helpers;

import manager.AppManager;
import model.AccountData;
import org.openqa.selenium.By;

public class LoginHelper extends HelperBase {

    public LoginHelper(AppManager manager) {
        super(manager);
    }

    public void login(AccountData user) {
        driver.findElement(By.linkText("Войти")).click();
        driver.findElement(By.cssSelector(".row__26fQN:nth-child(1) > input"))
                .sendKeys(user.getUsername());
        driver.findElement(By.id("password"))
                .sendKeys(user.getPassword());
        driver.findElement(By.cssSelector(".button__3eXSs")).click();
    }
}