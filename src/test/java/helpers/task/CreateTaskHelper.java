package helpers.task;

import helpers.HelperBase;
import manager.AppManager;
import model.TaskData;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CreateTaskHelper extends HelperBase {

    public CreateTaskHelper(AppManager manager) {
        super(manager);
    }

    public void createTask(TaskData task) {
        openTaskInput();
        enterTaskData(task);
        submitTask();
    }

    public void openTaskInput() {
        clickElement(By.id("add-task"));
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("#add-task .CodeMirror")
        ));
    }

    public void enterTaskData(TaskData task) {
        fillCodeMirrorField(By.cssSelector("#add-task .CodeMirror"), task.getTitle());
    }

    public void submitTask() {
        Actions actions = new Actions(driver);
        actions.sendKeys("\n").perform();
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
    }

    private void fillCodeMirrorField(By editorLocator, String text) {
        WebElement editor = wait.until(ExpectedConditions.presenceOfElementLocated(editorLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", editor);
        Actions actions = new Actions(driver);
        actions.sendKeys(text).perform();
    }

    private void clickElement(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.click();
    }
}