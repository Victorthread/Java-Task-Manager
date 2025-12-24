import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Task> tasks = new ArrayList<>();

        System.out.println("Welcome to Smart Task Manager 🚀");

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            if (choice == 1) {
                System.out.print("Enter task title: ");
                String title = scanner.nextLine();
                tasks.add(new Task(title));
                System.out.println("Task added!");

            } else if (choice == 2) {
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    System.out.println(
                        (i + 1) + ". " + task.getTitle() +
                        (task.isCompleted() ? " ✅" : " ❌")
                    );
                }

            } else if (choice == 3) {
                System.out.print("Enter task number: ");
                int index = scanner.nextInt() - 1;

                if (index >= 0 && index < tasks.size()) {
                    tasks.get(index).markCompleted();
                    System.out.println("Task completed!");
                } else {
                    System.out.println("Invalid task number.");
                }

            } else if (choice == 4) {
                System.out.println("Goodbye!");
                break;
            }
        }

        scanner.close();
    }
}
