import java.util.Scanner;

public class CLI {
    private TaskManager manager;
    private Scanner scanner = new Scanner(System.in);

    public CLI(TaskManager manager) {
        this.manager = manager;
    }

    public void start() {
        while (true) {
            System.out.println("\n1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. Mark Complete");
            System.out.println("4. View Tasks");
            System.out.println("5. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addTask();
                case 2 -> removeTask();
                case 3 -> completeTask();
                case 4 -> viewTasks();
                case 5 -> exit();
            }
        }
    }

    private void addTask() {
        System.out.print("Enter task: ");
        String title = scanner.nextLine();
        manager.addTask(title);
    }

    private void removeTask() {
        System.out.print("Enter task id: ");
        int id = scanner.nextInt();
        manager.removeTask(id);
    }

    private void completeTask() {
        System.out.print("Enter task id: ");
        int id = scanner.nextInt();
        manager.markComplete(id);
    }

    private void viewTasks() {
        for (Task t : manager.getTasks()) {
            System.out.println(t);
        }
    }

    private void exit() {
        FileHandler.save(manager.getTasks());
        System.out.println("Saved. Goodbye.");
        System.exit(0);
    }
}