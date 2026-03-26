public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();

        manager.setTasks(FileHandler.load());

        CLI cli = new CLI(manager);
        cli.start();
    }
}