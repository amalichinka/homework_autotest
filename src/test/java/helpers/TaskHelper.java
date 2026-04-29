package helpers;

import manager.AppManager;
import model.TaskData;
import helpers.task.CreateTaskHelper;
import helpers.task.VerificationTaskHelper;
import helpers.task.DeleteTaskHelper;

public class TaskHelper {

    private final CreateTaskHelper creation;
    private final VerificationTaskHelper verification;
    private final DeleteTaskHelper deletion;

    public TaskHelper(AppManager manager) {
        this.creation = new CreateTaskHelper(manager);
        this.verification = new VerificationTaskHelper(manager);
        this.deletion = new DeleteTaskHelper(manager);
    }

    public void openTaskInput() {
        creation.openTaskInput();
    }

    public void enterTaskData(TaskData task) {
        creation.enterTaskData(task);
    }

    public void submitTask() {
        creation.submitTask();
    }

    public void createTask(TaskData task) {
        creation.createTask(task);
    }

    public boolean isTaskPresent(String title) {
        return verification.isTaskPresent(title);
    }

    public void deleteTask(String title) {
        deletion.deleteTask(title);
    }
}