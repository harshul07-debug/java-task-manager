import java.util.List;
import java.util.Scanner;

/** Console menu for the task manager. */
public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager("tasks.txt");
        Scanner in = new Scanner(System.in);

        System.out.println("=== Task Manager ===");
        while (true) {
            System.out.println("\n1) Show tasks  2) Add task  3) Mark done  4) Delete task  5) Quit");
            System.out.print("Choose: ");
            if (!in.hasNextLine()) break;          // input ended
            String choice = in.nextLine().trim();

            switch (choice) {
                case "1" -> showTasks(manager.getTasks());
                case "2" -> {
                    System.out.print("Task title: ");
                    String title = in.hasNextLine() ? in.nextLine().trim() : "";
                    if (title.isEmpty()) System.out.println("Title cannot be empty.");
                    else System.out.println("Added: " + manager.add(title));
                }
                case "3" -> {
                    int id = askForId(in);
                    if (id >= 0) System.out.println(manager.complete(id) ? "Marked done." : "No task with that id.");
                }
                case "4" -> {
                    int id = askForId(in);
                    if (id >= 0) System.out.println(manager.delete(id) ? "Deleted." : "No task with that id.");
                }
                case "5" -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Please enter a number from 1 to 5.");
            }
        }
    }

    private static void showTasks(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet. Choose 2 to add one.");
            return;
        }
        tasks.forEach(System.out::println);
    }

    /** Asks for a task id. Returns -1 if the input is not a number. */
    private static int askForId(Scanner in) {
        System.out.print("Task id: ");
        String text = in.hasNextLine() ? in.nextLine().trim() : "";
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            System.out.println("That is not a number.");
            return -1;
        }
    }
}
