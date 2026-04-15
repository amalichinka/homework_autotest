package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import model.AccountData;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Dimension;

public class TestBase {
    protected WebDriver driver;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1440, 819));
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    public void openHomePage() {
        driver.get("https://ticktick.com/");
    }

    public void login(AccountData user) {
        driver.findElement(By.linkText("Войти")).click();
        driver.findElement(By.cssSelector(".row__26fQN:nth-child(1) > input")).sendKeys(user.getUsername());
        driver.findElement(By.id("password")).sendKeys(user.getPassword());
        driver.findElement(By.cssSelector(".button__3eXSs")).click();
    }
}