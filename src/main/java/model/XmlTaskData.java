package model;

import javax.xml.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "ArrayOfTaskData")
@XmlAccessorType(XmlAccessType.FIELD)
public class XmlTaskData {

    @XmlElement(name = "TaskData")
    private List<TaskDataWrapper> tasks = new ArrayList<>();

    public List<TaskDataWrapper> getTasks() { return tasks; }
    public void setTasks(List<TaskDataWrapper> tasks) { this.tasks = tasks; }

    @XmlAccessorType(XmlAccessType.FIELD)
    public static class TaskDataWrapper {
        @XmlElement
        private String title;

        public TaskDataWrapper() {}

        public TaskDataWrapper(String title) {
            this.title = title;
        }

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public TaskData toTaskData() {
            return new TaskData(title);
        }
    }
}