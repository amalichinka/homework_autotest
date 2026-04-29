package tests;

import base.TestBase;
import model.AccountData;
import model.TaskData;
import org.junit.Assert;
import org.junit.Test;

public class CreateTaskTest extends TestBase {

    @Test
    public void createTaskTest() {
        AccountData user = new AccountData("kremenamalia17@mail.ru", "TestParol");
        TaskData task = new TaskData("Тестовая задача");

        app.getNavigation().goToHomePage();
        app.getLogin().login(user);
        app.getNavigation().waitForAddTask();

        app.getTask().openTaskInput();
        app.getTask().enterTaskData(task);
        app.getTask().submitTask();

        Assert.assertTrue("Задача '" + task.getTitle() + "' не найдена в списке",
                app.getTask().isTaskPresent(task.getTitle()));
    }
}