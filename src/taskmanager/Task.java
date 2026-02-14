package taskmanager;

public class Task {
    private String taskName;
    private String priority;

    public Task(String taskName, String priority) {
        this.taskName = taskName;
        this.priority = priority;
    }

    public String getTaskName() {
        return taskName;
    }

    public String getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return "Task: " + taskName + " | Priority: " + priority;
    }
}
