package tests;

import base.AuthBase;
import model.TaskData;
import org.junit.Assert;
import org.junit.Test;

public class CreateTaskTest extends AuthBase {

    @Test
    public void createTaskTest() {
        TaskData task = new TaskData("Тестовая задача");

        app.getTask().createTask(task);

        Assert.assertTrue("Задача '" + task.getTitle() + "' не найдена в списке",
                app.getTask().isTaskPresent(task.getTitle()));
    }
}