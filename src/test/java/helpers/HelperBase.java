package helpers;

import manager.AppManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HelperBase {
    protected AppManager manager;
    protected WebDriver driver;
    protected WebDriverWait wait;

    public HelperBase(AppManager manager) {
        this.manager = manager;
        this.driver = manager.getDriver();
        this.wait = manager.getWait();
    }

    public boolean isElementPresent(By by) {
        try {
            driver.findElement(by);
            return true;
        } catch (org.openqa.selenium.NoSuchElementException e) {
            return false;
        }
    }
}