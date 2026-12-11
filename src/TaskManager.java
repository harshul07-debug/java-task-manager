import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Holds the list of tasks and saves/loads them from a text file. */
public class TaskManager {
    private final List<Task> tasks = new ArrayList<>();
    private final Path file;
    private int nextId = 1;

    public TaskManager(String fileName) {
        this.file = Path.of(fileName);
        load();
    }

    public List<Task> getTasks() { return tasks; }

    public Task add(String title) {
        Task task = new Task(nextId++, title.replace("|", " ").trim(), false);
        tasks.add(task);
        save();
        return task;
    }

    /** Returns true if a task with this id was found and marked done. */
    public boolean complete(int id) {
        Task task = find(id);
        if (task == null) return false;
        task.markDone();
        save();
        return true;
    }

    /** Returns true if a task with this id was found and removed. */
    public boolean delete(int id) {
        Task task = find(id);
        if (task == null) return false;
        tasks.remove(task);
        save();
        return true;
    }

    private Task find(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) return t;
        }
        return null;
    }

    private void save() {
        List<String> lines = new ArrayList<>();
        for (Task t : tasks) lines.add(t.toFileLine());
        try {
            Files.write(file, lines);
        } catch (IOException e) {
            System.out.println("Warning: could not save tasks (" + e.getMessage() + ")");
        }
    }

    private void load() {
        if (!Files.exists(file)) return;
        try {
            for (String line : Files.readAllLines(file)) {
                Task t = Task.fromFileLine(line);
                if (t != null) {
                    tasks.add(t);
                    nextId = Math.max(nextId, t.getId() + 1);
                }
            }
        } catch (IOException e) {
            System.out.println("Warning: could not read saved tasks (" + e.getMessage() + ")");
        }
    }
}
