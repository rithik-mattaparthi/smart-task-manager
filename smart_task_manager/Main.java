import service.TaskService;
import service.UserService;
import model.Task;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserService userService = new UserService();
        TaskService taskService = new TaskService();

        System.out.println("=== Smart Task & Productivity Manager ===");

        System.out.println("1. Register\n2. Login");
        int choice = sc.nextInt();
        sc.nextLine();

        boolean loggedIn = false;

        if (choice == 1) {
            System.out.print("Username: ");
            String u = sc.nextLine();
            System.out.print("Password: ");
            String p = sc.nextLine();

            if (userService.register(u, p)) {
                System.out.println("Registered successfully!");
                loggedIn = true;
            } else {
                System.out.println("User already exists!");
            }
        } else {
            System.out.print("Username: ");
            String u = sc.nextLine();
            System.out.print("Password: ");
            String p = sc.nextLine();

            if (userService.login(u, p)) {
                System.out.println("Login successful!");
                loggedIn = true;
            } else {
                System.out.println("Invalid credentials!");
            }
        }

        while (loggedIn) {
            System.out.println("\n1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task Completed");
            System.out.println("4. Exit");

            int opt = sc.nextInt();
            sc.nextLine();

            switch (opt) {
                case 1:
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Priority (High/Medium/Low): ");
                    String priority = sc.nextLine();
                    System.out.print("Deadline (YYYY-MM-DD): ");
                    LocalDate date = LocalDate.parse(sc.nextLine());
                    taskService.addTask(title, priority, date);
                    System.out.println("Task added!");
                    break;

                case 2:
                    List<Task> tasks = taskService.getAllTasks();
                    for (int i = 0; i < tasks.size(); i++) {
                        System.out.println(i + ". " + tasks.get(i));
                    }
                    break;

                case 3:
                    System.out.print("Enter task index: ");
                    int idx = sc.nextInt();
                    taskService.markCompleted(idx);
                    System.out.println("Task marked completed!");
                    break;

                case 4:
                    loggedIn = false;
                    System.out.println("Goodbye!");
                    break;
            }
        }
    }
}
