package service;

import model.Task;
import java.util.ArrayList;
import exception.TaskNotFoundException;
import java.time.LocalDate;

public class TaskService {

    private ArrayList<Task> tasks;

    public TaskService() {
        tasks = new ArrayList<>();
    }

    public void addTask(Task task) {
        tasks.add(task);
        System.out.println("Task added successfully.");
    }

    public void viewTasks() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    public void viewTasksByDeveloper(int developerId) {

        boolean found = false;

        for (Task task : tasks) {

            if (task.getDeveloperId() == developerId) {

                System.out.println(task);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No tasks assigned.");
        }
    }

    public void viewOverdueTasks() {

        boolean found = false;

        for (Task task : tasks) {

            if (!task.isCompleted()
                    && task.getDueDate().isBefore(LocalDate.now())) {

                System.out.println(task);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No overdue tasks.");
        }
    }

    public Task searchTask(int id) throws TaskNotFoundException {

        for (Task task : tasks) {

            if (task.getId() == id) {
                return task;
            }
        }

        throw new TaskNotFoundException("Task not found.");
    }

    public void completeTask(int id) {

        try {

            Task task = searchTask(id);
            task.markCompleted();

            System.out.println("Task completed successfully.");

        } catch (TaskNotFoundException e) {

            System.out.println(e.getMessage());

        }
    }

    public void updateTask(int id, String title, String description) {

        try {

            Task task = searchTask(id);

            task.setTitle(title);
            task.setDescription(description);

            System.out.println("Task updated successfully.");

        } catch (TaskNotFoundException e) {

            System.out.println(e.getMessage());

        }
    }

    public void deleteTask(int id) {

        try {

            Task task = searchTask(id);

            tasks.remove(task);

            System.out.println("Task deleted successfully.");

        } catch (TaskNotFoundException e) {

            System.out.println(e.getMessage());

        }
    }

    public void viewCompletedTasks() {

        boolean found = false;

        for (Task task : tasks) {

            if (task.isCompleted()) {
                System.out.println(task);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No completed tasks.");
        }
    }

    public void viewPendingTasks() {

        boolean found = false;

        for (Task task : tasks) {

            if (!task.isCompleted()) {
                System.out.println(task);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No pending tasks.");
        }
    }

    public ArrayList<Task> getAllTasks() {
        return tasks;
    }
}