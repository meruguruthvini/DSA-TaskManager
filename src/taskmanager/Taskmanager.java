package taskmanager;

import java.util.ArrayList;
import java.util.HashSet;

public class TaskManager {

    private ArrayList<Task> taskList = new ArrayList<>();
    private HashSet<String> taskNames = new HashSet<>();

    public void addTask(Task task) {

        if (taskNames.contains(task.getTaskName())) {
            System.out.println("Duplicate task! Not added.");
            return;
        }

        taskList.add(task);
        taskNames.add(task.getTaskName());

        System.out.println("Task added successfully.");
    }

    public void displayTasks() {
        for (Task task : taskList) {
            System.out.println(task);
        }
    }
}
