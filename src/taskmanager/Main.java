package taskmanager;

public class Main {

    public static void main(String[] args) {

        TaskManager manager = new TaskManager();

        manager.addTask(new Task("Fix Login Bug", "High"));
        manager.addTask(new Task("Fix Login Bug", "High")); // duplicate
        manager.addTask(new Task("Add Dashboard", "Medium"));

        manager.displayTasks();
    }
}
