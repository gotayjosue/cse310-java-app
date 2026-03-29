import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();
        boolean running = true; // Variable

        while (running) { // Loop
            System.out.println("\n=== Task Manager ===");
            System.out.println("1. List tasks");
            System.out.println("2. Add task");
            System.out.println("3. Edit task");
            System.out.println("4. Delete task");
            System.out.println("5. Mark task as completed");
            System.out.println("6. Generate task report");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String input = scanner.nextLine();
            int option = -1;
            try {
                option = Integer.parseInt(input); // Expression
            } catch (NumberFormatException e) {
                // Handled in default case
            }

            switch (option) { // Conditional
                case 1:
                    System.out.println("\n--- Task List ---");
                    manager.listTasks();
                    break;
                case 2:
                    System.out.print("Description of the new task: ");
                    String desc = scanner.nextLine();
                    manager.addTask(new PersonalTask(desc));
                    System.out.println("Task added successfully!");
                    break;
                case 3:
                    System.out.print("Task number to edit: ");
                    int editIndex = parseIndex(scanner.nextLine());
                    System.out.print("New description: ");
                    String newDesc = scanner.nextLine();
                    manager.editTask(editIndex, newDesc);
                    break;
                case 4:
                    System.out.print("Task number to delete: ");
                    int delIndex = parseIndex(scanner.nextLine());
                    manager.deleteTask(delIndex);
                    break;
                case 5:
                    System.out.print("Task number to complete: ");
                    int compIndex = parseIndex(scanner.nextLine());
                    manager.completeTask(compIndex);
                    break;
                case 6:
                    manager.printReport();
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        }
        scanner.close();
    }

    // Helper Function
    private static int parseIndex(String input) {
        try {
            return Integer.parseInt(input) - 1; // Expression to convert 1-based UI to 0-based index
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
