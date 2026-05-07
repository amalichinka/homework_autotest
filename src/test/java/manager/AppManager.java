package manager;

import helpers.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AppManager {
    private static final ThreadLocal<AppManager> appInstance = new ThreadLocal<>();

    private WebDriver driver;
    private WebDriverWait wait;
    private final String baseURL;

    private NavigationHelper navigation;
    private LoginHelper login;
    private TaskHelper task;

    private AppManager() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1440, 819));

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        baseURL = utils.Settings.getBaseUrl();
        driver.manage().timeouts().implicitlyWait(
                java.time.Duration.ofSeconds(utils.Settings.getTimeout()));

        navigation = new NavigationHelper(this, baseURL);
        login = new LoginHelper(this);
        task = new TaskHelper(this);
    }

    public static AppManager getInstance() {
        if (appInstance.get() == null) {
            AppManager newInstance = new AppManager();
            appInstance.set(newInstance);
        }
        return appInstance.get();
    }

    public WebDriver getDriver() { return driver; }
    public WebDriverWait getWait() { return wait; }
    public String getBaseURL() { return baseURL; }
    public NavigationHelper getNavigation() { return navigation; }
    public LoginHelper getLogin() { return login; }
    public TaskHelper getTask() { return task; }

    public void stop() {
        if (driver != null) {
            driver.quit();
            appInstance.remove();
        }
    }
}