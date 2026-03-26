import java.io.*;
import java.util.ArrayList;

public class FileHandler {
    private static final String FILE_NAME = "tasks.txt";

    public static void save(ArrayList<Task> tasks) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Task t : tasks) {
                writer.write(t.getId() + "," + t.getTitle() + "," + t.isCompleted());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    public static ArrayList<Task> load() {
        ArrayList<Task> tasks = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String title = parts[1];
                boolean completed = Boolean.parseBoolean(parts[2]);

                tasks.add(new Task(id, title, completed));
            }
        } catch (IOException e) {
            System.out.println("No existing file found.");
        }

        return tasks;
    }
}