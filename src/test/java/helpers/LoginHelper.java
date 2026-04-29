package helpers;

import manager.AppManager;
import model.AccountData;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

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

    public boolean isLoggedIn() {
        try {
            wait = new org.openqa.selenium.support.ui.WebDriverWait(
                    driver, java.time.Duration.ofSeconds(2));
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("add-task")));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void loginIfNeeded(AccountData user) {
        if (isLoggedIn()) {
            System.out.println("Уже авторизован, пропускаю логин");
            return;
        }
        System.out.println("Выполняю логин...");
        login(user);

    }
}