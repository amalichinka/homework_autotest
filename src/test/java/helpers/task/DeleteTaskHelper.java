package helpers.task;

import helpers.HelperBase;
import manager.AppManager;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DeleteTaskHelper extends HelperBase {

    private VerificationTaskHelper verification;

    public DeleteTaskHelper(AppManager manager) {
        super(manager);
        this.verification = new VerificationTaskHelper(manager);
    }

    public void deleteTask(String taskTitle) {
        System.out.println("Удаление задачи: " + taskTitle);
        WebElement task = verification.findTaskByTitle(taskTitle);
        Actions actions = new Actions(driver);
        actions.contextClick(task).perform();
        try { Thread.sleep(300); } catch (InterruptedException e) {}
        By contextMenu = By.id("task-menu-view");
        wait.until(ExpectedConditions.presenceOfElementLocated(contextMenu));
        By deleteOption = By.cssSelector("#task-menu-view li.deleteItem");
        WebElement deleteBtn = wait.until(ExpectedConditions.elementToBeClickable(deleteOption));
        WebElement clickableArea = deleteBtn.findElement(By.cssSelector(".dropdown-toggle"));
        clickableArea.click();
        waitForTaskToDisappear(taskTitle);
        System.out.println("Задача удалена");
    }

    private void waitForTaskToDisappear(String taskTitle) {
        try { Thread.sleep(500); } catch (InterruptedException e) {}
    }
}