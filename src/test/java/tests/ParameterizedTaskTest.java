package tests;

import base.AuthBase;
import model.TaskData;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import utils.XmlDataLoader;

import java.util.Collection;

@RunWith(Parameterized.class)
public class ParameterizedTaskTest extends AuthBase {

    private final TaskData task;

    public ParameterizedTaskTest(TaskData task) {
        this.task = task;
    }

    @Parameterized.Parameters(name = "XML_Task: {0}")
    public static Collection<Object[]> taskDataFromXml() {
        String projectDir = System.getProperty("user.dir");
        String xmlPath = projectDir + "/tasks.xml";
        System.out.println("📂 Загрузка данных из: " + xmlPath);
        return XmlDataLoader.loadTasksFromXml(xmlPath);
    }

    @Test
    public void testCreateAndDeleteTaskFromXml() {
        app.getTask().createTask(task);

        Assert.assertTrue("Задача '" + task.getTitle() + "' не создана",
                app.getTask().isTaskPresent(task.getTitle()));

        app.getTask().deleteTask(task.getTitle());

        Assert.assertFalse("Задача '" + task.getTitle() + "' не удалена",
                app.getTask().isTaskPresent(task.getTitle()));
    }
}