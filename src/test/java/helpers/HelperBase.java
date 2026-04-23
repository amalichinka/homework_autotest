package helpers;

import manager.AppManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HelperBase {
    protected AppManager manager;
    protected WebDriver driver;

    public HelperBase(AppManager manager) {
        this.manager = manager;
        this.driver = manager.getDriver();
    }
}