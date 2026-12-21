import java.util.Objects;

public class Task {
    private final int id;
    private final String title;
    private final String assignee;
    private final int priority;
    private final boolean done;

    public Task(int id, String title, String assignee, int priority, boolean done) {
        if (id <= 0) throw new IllegalArgumentException("ID должен быть больше 0");
        if (title == null || title.trim().isEmpty()) throw new IllegalArgumentException("Название не может быть пустым");
        if (assignee == null || assignee.trim().isEmpty()) throw new IllegalArgumentException("Исполнитель не может быть пустым");
        if (priority < 1 || priority > 5) throw new IllegalArgumentException("Приоритет должен быть от 1 до 5");
        this.id = id;
        this.title = title;
        this.assignee = assignee;
        this.priority = priority;
        this.done = done;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAssignee() { return assignee; }
    public int getPriority() { return priority; }
    public boolean isDone() { return done; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Task)) return false;
        Task task = (Task) o;
        return id == task.id;
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return "Task{id=" + id + ", title='" + title + "', assignee='" + assignee +
                "', priority=" + priority + ", done=" + done + '}';
    }
}