import java.time.LocalDate;

public class Task implements Manageable {
    private String title;
    private String description;
    private LocalDate dueDate;
    private TaskStatus status;
    private String assignee;

    public Task(String title, String description, LocalDate dueDate) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.status = TaskStatus.TODO;
        this.assignee = null;
    }


    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public String getAssignee() {
        return assignee;
    }


    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }


    @Override
    public void assign() {
        if (assignee == null) {
            System.out.println("Задача \"" + title + "\" не назначена никому.");
        } else {
            System.out.println("Задача \"" + title + "\" назначена на " + assignee);
        }
    }

    @Override
    public void start() {
        if (status == TaskStatus.TODO) {
            status = TaskStatus.IN_PROGRESS;
            System.out.println("Задача \"" + title + "\" начата.");
        } else if (status == TaskStatus.IN_PROGRESS) {
            System.out.println("Задача \"" + title + "\" уже в процессе выполнения.");
        } else {
            System.out.println("Задача \"" + title + "\" уже завершена.");
        }
    }

    @Override
    public void complete() {
        if (status != TaskStatus.DONE) {
            status = TaskStatus.DONE;
            System.out.println("Задача \"" + title + "\" завершена.");
        } else {
            System.out.println("Задача \"" + title + "\" уже завершена.");
        }
    }


    public final String getTaskInfo() {
        return "Задача: " + title +
                "\nОписание: " + description +
                "\nСрок: " + dueDate +
                "\nСтатус: " + status +
                "\nИсполнитель: " + (assignee != null ? assignee : "Не назначен");
    }

    public final boolean isOverdue() {
        if (status == TaskStatus.DONE) {
            return false;
        }
        return LocalDate.now().isAfter(dueDate);
    }

    @Override
    public String toString() {
        return "Task{title='" + title + "', status=" + status + ", dueDate=" + dueDate +
                ", assignee=" + (assignee != null ? assignee : "null") + "}";
    }
}