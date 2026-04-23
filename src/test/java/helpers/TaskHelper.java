package helpers;

import manager.AppManager;
import model.TaskData;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class TaskHelper extends HelperBase {

    public TaskHelper(AppManager manager) {
        super(manager);
    }

    public void createTask(TaskData task) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        driver.findElement(By.id("add-task")).click();

        WebElement codeMirrorDiv = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.cssSelector("#add-task .CodeMirror")));

        wait.until(d ->
                (Boolean) js.executeScript(
                        "return arguments[0].CodeMirror !== undefined", codeMirrorDiv));

        js.executeScript(
                "var cm = arguments[0].CodeMirror; cm.setValue(arguments[1]); cm.refresh();",
                codeMirrorDiv, task.getTitle());

        js.executeScript(
                "var cm = arguments[0].CodeMirror; cm.execCommand('newlineAndIndent');",
                codeMirrorDiv);
    }
}