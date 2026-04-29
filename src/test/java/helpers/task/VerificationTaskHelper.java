package helpers.task;

import helpers.HelperBase;
import manager.AppManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class VerificationTaskHelper extends HelperBase {

    public VerificationTaskHelper(AppManager manager) {
        super(manager);
    }

    public boolean isTaskPresent(String taskTitle) {
        return isElementPresent(getByTaskTitle(taskTitle));
    }

    public WebElement findTaskByTitle(String taskTitle) {
        By taskLocator = getByTaskTitle(taskTitle);
        return wait.until(ExpectedConditions.presenceOfElementLocated(taskLocator));
    }

    public By getByTaskTitle(String taskTitle) {
        String escapedTitle = taskTitle.replace("'", "\\'");
        return By.xpath("//div[contains(@class, 'task') or contains(@class, 'item')]//span[text()='" + escapedTitle + "']");
    }
}