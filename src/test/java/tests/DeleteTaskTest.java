package tests;

import base.TestBase;
import model.AccountData;
import model.TaskData;
import org.junit.Assert;
import org.junit.Test;

public class DeleteTaskTest extends TestBase {

    @Test
    public void testDeleteTask() {
        AccountData user = new AccountData("kremenamalia17@mail.ru", "TestParol");
        TaskData task = TaskData.createRandom();

        app.getNavigation().goToHomePage();
        app.getLogin().loginIfNeeded(user);
        app.getNavigation().waitForAddTask();

        app.getTask().openTaskInput();
        app.getTask().enterTaskData(task);
        app.getTask().submitTask();

        Assert.assertTrue("Задача '" + task.getTitle() + "' не создана",
                app.getTask().isTaskPresent(task.getTitle()));

        app.getTask().deleteTask(task.getTitle());

        Assert.assertFalse("Задача '" + task.getTitle() + "' не удалена",
                app.getTask().isTaskPresent(task.getTitle()));
    }
}