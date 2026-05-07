package tests;

import base.AuthBase;
import model.TaskData;
import org.junit.Assert;
import org.junit.Test;

public class DeleteTaskTest extends AuthBase {

    @Test
    public void testDeleteTask() {
        TaskData task = TaskData.createRandom();

        app.getTask().createTask(task);
        Assert.assertTrue("Задача не создана",
                app.getTask().isTaskPresent(task.getTitle()));

        app.getTask().deleteTask(task.getTitle());
        Assert.assertFalse("Задача не удалена",
                app.getTask().isTaskPresent(task.getTitle()));
    }
}