/** One to-do item: an id, a title and a done/not-done flag. */
public class Task {
    private final int id;
    private final String title;
    private boolean done;

    public Task(int id, String title, boolean done) {
        this.id = id;
        this.title = title;
        this.done = done;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public boolean isDone() { return done; }
    public void markDone() { this.done = true; }

    /** Format used when saving to the file: id|done|title */
    public String toFileLine() {
        return id + "|" + done + "|" + title;
    }

    /** Rebuilds a Task from a saved line. Returns null if the line is damaged. */
    public static Task fromFileLine(String line) {
        String[] parts = line.split("\\|", 3);
        if (parts.length < 3) return null;
        try {
            return new Task(Integer.parseInt(parts[0]), parts[2], Boolean.parseBoolean(parts[1]));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    @Override
    public String toString() {
        return String.format("%3d. [%s] %s", id, done ? "x" : " ", title);
    }
}
