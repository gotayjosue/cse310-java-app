import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TaskManager implements Reportable {
    // 1. Data structure from Java Collection Framework (ArrayList)
    private List<Task> tasks;
    private final String FILE_NAME = "tasks.txt";

    public TaskManager() {
        tasks = new ArrayList<>();
        loadTasks(); // Load data from file at startup
    }

    public void addTask(Task task) {
        tasks.add(task);
        saveTasks();
    }

    public void editTask(int index, String newDescription) {
        if (isValidIndex(index)) { // Conditionals
            tasks.get(index).setDescription(newDescription);
            saveTasks();
        } else {
            System.out.println("Invalid task index.");
        }
    }

    public void deleteTask(int index) {
        if (isValidIndex(index)) {
            tasks.remove(index);
            saveTasks();
        } else {
            System.out.println("Invalid task index.");
        }
    }

    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks registered.");
            return;
        }
        for (int i = 0; i < tasks.size(); i++) { // Loops and Expressions
            System.out.println((i + 1) + ". " + tasks.get(i).toString());
        }
    }

    public void completeTask(int index) {
        if (isValidIndex(index)) {
            tasks.get(index).markAsCompleted();
            saveTasks();
        } else {
            System.out.println("Invalid task index.");
        }
    }

    private boolean isValidIndex(int index) { // Functions
        return index >= 0 && index < tasks.size();
    }

    // Implementing interface method
    @Override
    public void printReport() {
        int total = tasks.size(); // Variables
        int completed = 0;
        
        for (Task task : tasks) { // Loop
            if (task.isCompleted()) { // Conditional
                completed++;
            }
        }
        
        System.out.println("\n--- Task Report ---");
        System.out.println("Total tasks: " + total);
        System.out.println("Completed tasks: " + completed);
        System.out.println("Pending tasks: " + (total - completed)); // Expression
        System.out.println("-------------------");
    }

    // 2. Read and write to a file (File I/O)
    private void saveTasks() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Task task : tasks) {
                // Simple serialization separated by '|'
                writer.write(task.getTaskType() + "|" + task.isCompleted() + "|" + task.getDescription());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    private void loadTasks() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return; // Exit if file doesn't exist yet
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) { // Loop processing file content
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    String type = parts[0];
                    boolean completed = Boolean.parseBoolean(parts[1]);
                    String description = parts[2];

                    Task task;
                    if (type.equals("Personal")) { // Conditionals
                        task = new PersonalTask(description);
                        if (completed) {
                            task.markAsCompleted();
                        }
                        tasks.add(task);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        }
    }
}
