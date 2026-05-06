package model;

import java.util.UUID;

public class TaskData {
    private final String title;

    public TaskData(String title) {
        this.title = title;
    }

    public static TaskData createRandom() {
        String uniqueId = UUID.randomUUID().toString().substring(0, 8);
        return new TaskData("Test_" + uniqueId);
    }

    public String getTitle() {
        return title;
    }
}