package manager;

import helpers.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Dimension;

public class AppManager {
    private WebDriver driver;
    private final String baseURL;

    private NavigationHelper navigation;
    private LoginHelper login;
    private TaskHelper task;

    public AppManager() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1440, 819));
        baseURL = "https://ticktick.com/";

        navigation = new NavigationHelper(this, baseURL);
        login = new LoginHelper(this);
        task = new TaskHelper(this);
    }

    public WebDriver getDriver() {
        return driver;
    }

    public String getBaseURL() {
        return baseURL;
    }

    public NavigationHelper getNavigation() {
        return navigation;
    }

    public LoginHelper getLogin() {
        return login;
    }

    public TaskHelper getTask() {
        return task;
    }

    public void stop() {
        if (driver != null) {
            driver.quit();
        }
    }
}