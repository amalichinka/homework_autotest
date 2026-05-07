package helpers;

import manager.AppManager;
import model.AccountData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginHelper extends HelperBase {

    public LoginHelper(AppManager manager) {
        super(manager);
    }

    public boolean isLoggedIn() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("add-task")));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void logout() {
        try {
            WebElement userMenu = driver.findElement(By.id("tl-bar-user"));
            userMenu.click();
            WebElement logoutBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("[data-menu-id$='-logout']")));
            logoutBtn.click();

            wait.until(ExpectedConditions.presenceOfElementLocated(By.linkText("Войти")));

            System.out.println("Выполнен выход из аккаунта");
        } catch (Exception e) {
            System.out.println("Не удалось выполнить выход: " + e.getMessage());
        }
    }

    public void login(AccountData user) {
        if (isLoggedIn()) {
            return;
        }

        driver.get(manager.getBaseURL());

        try {
            driver.findElement(By.linkText("Войти")).click();
        } catch (Exception e) {
        }

        driver.findElement(By.cssSelector(".row__26fQN:nth-child(1) > input"))
                .sendKeys(user.getUsername());
        driver.findElement(By.id("password"))
                .sendKeys(user.getPassword());
        driver.findElement(By.cssSelector(".button__3eXSs"))
                .click();

        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("add-task")));
    }

    @Deprecated
    public void loginRaw(AccountData user) {
        driver.findElement(By.linkText("Войти")).click();
        driver.findElement(By.cssSelector(".row__26fQN:nth-child(1) > input"))
                .sendKeys(user.getUsername());
        driver.findElement(By.id("password"))
                .sendKeys(user.getPassword());
        driver.findElement(By.cssSelector(".button__3eXSs"))
                .click();
    }
}