import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Project implements Manageable {
    private String name;
    private String description;
    private List<Task> tasks;
    private String projectManager;

    public Project(String name, String description, String projectManager) {
        this.name = name;
        this.description = description;
        this.projectManager = projectManager;
        this.tasks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Task> getTasks() {
        return new ArrayList<>(tasks);
    }

    public String getProjectManager() {
        return projectManager;
    }

    public void setProjectManager(String projectManager) {
        this.projectManager = projectManager;
    }


    public void addTask(Task task) {
        tasks.add(task);
        System.out.println("Задача \"" + task.getTitle() + "\" добавлена в проект \"" + name + "\"");
    }

    public boolean removeTask(String title) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getTitle().equals(title)) {
                tasks.remove(i);
                System.out.println("Задача \"" + title + "\" удалена из проекта \"" + name + "\"");
                return true;
            }
        }
        System.out.println("Задача \"" + title + "\" не найдена в проекте \"" + name + "\"");
        return false;
    }

    public Task findTask(String title) {
        for (Task task : tasks) {
            if (task.getTitle().equals(title)) {
                return task;
            }
        }
        return null;
    }


    public void sortTasksByTitle() {
        Collections.sort(tasks, TaskComparator.BY_TITLE);
        System.out.println("Задачи отсортированы по названию");
    }

    public void sortTasksByDueDate() {
        Collections.sort(tasks, TaskComparator.BY_DUE_DATE);
        System.out.println("Задачи отсортированы по сроку выполнения");
    }

    public void sortTasksByStatus() {
        Collections.sort(tasks, TaskComparator.BY_STATUS);
        System.out.println("Задачи отсортированы по статусу");
    }


    @Override
    public void assign() {
        System.out.println("Проект \"" + name + "\" под руководством " + projectManager);
        for (Task task : tasks) {
            task.assign();
        }
    }

    @Override
    public void start() {
        System.out.println("Запуск всех задач проекта \"" + name + "\"");
        for (Task task : tasks) {
            task.start();
        }
    }

    @Override
    public void complete() {
        System.out.println("Завершение всех задач проекта \"" + name + "\"");
        for (Task task : tasks) {
            task.complete();
        }
    }


    public static class TaskComparator {
        public static final Comparator<Task> BY_TITLE = new Comparator<Task>() {
            @Override
            public int compare(Task t1, Task t2) {
                return t1.getTitle().compareToIgnoreCase(t2.getTitle());
            }
        };

        public static final Comparator<Task> BY_DUE_DATE = new Comparator<Task>() {
            @Override
            public int compare(Task t1, Task t2) {
                return t1.getDueDate().compareTo(t2.getDueDate());
            }
        };

        public static final Comparator<Task> BY_STATUS = new Comparator<Task>() {
            @Override
            public int compare(Task t1, Task t2) {
                return t1.getStatus().compareTo(t2.getStatus());
            }
        };
    }


    public static class ProjectStats {
        private String projectName;
        private int totalTasks;
        private int todoTasks;
        private int inProgressTasks;
        private int doneTasks;
        private int overdueTasks;

        public ProjectStats(Project project) {
            this.projectName = project.getName();
            calculateStats(project);
        }

        private void calculateStats(Project project) {
            totalTasks = project.tasks.size();
            todoTasks = 0;
            inProgressTasks = 0;
            doneTasks = 0;
            overdueTasks = 0;

            for (Task task : project.tasks) {
                switch (task.getStatus()) {
                    case TODO:
                        todoTasks++;
                        break;
                    case IN_PROGRESS:
                        inProgressTasks++;
                        break;
                    case DONE:
                        doneTasks++;
                        break;
                }

                if (task.isOverdue()) {
                    overdueTasks++;
                }
            }
        }

        public String getProjectName() {
            return projectName;
        }

        public int getTotalTasks() {
            return totalTasks;
        }

        public int getTodoTasks() {
            return todoTasks;
        }

        public int getInProgressTasks() {
            return inProgressTasks;
        }

        public int getDoneTasks() {
            return doneTasks;
        }

        public int getOverdueTasks() {
            return overdueTasks;
        }

        public double getCompletionRate() {
            if (totalTasks == 0) {
                return 0.0;
            }
            return (double) doneTasks / totalTasks * 100;
        }

        @Override
        public String toString() {
            return String.format(
                    "Статистика проекта \"%s\":\n" +
                            "Всего задач: %d\n" +
                            "Запланировано: %d\n" +
                            "В работе: %d\n" +
                            "Завершено: %d\n" +
                            "Просрочено: %d\n" +
                            "Процент выполнения: %.1f%%",
                    projectName, totalTasks, todoTasks, inProgressTasks,
                    doneTasks, overdueTasks, getCompletionRate()
            );
        }


        public static String getOverallStats(Project... projects) {
            int totalTasks = 0;
            int totalTodo = 0;
            int totalInProgress = 0;
            int totalDone = 0;
            int totalOverdue = 0;

            for (Project project : projects) {
                ProjectStats stats = new ProjectStats(project);
                totalTasks += stats.getTotalTasks();
                totalTodo += stats.getTodoTasks();
                totalInProgress += stats.getInProgressTasks();
                totalDone += stats.getDoneTasks();
                totalOverdue += stats.getOverdueTasks();
            }

            return String.format(
                    "Общая статистика по всем проектам:\n" +
                            "Всего задач: %d\n" +
                            "Запланировано: %d\n" +
                            "В работе: %d\n" +
                            "Завершено: %d\n" +
                            "Просрочено: %d\n" +
                            "Общий процент выполнения: %.1f%%",
                    totalTasks, totalTodo, totalInProgress, totalDone,
                    totalOverdue, totalTasks > 0 ? (double) totalDone / totalTasks * 100 : 0.0
            );
        }
    }

    @Override
    public String toString() {
        return "Project{name='" + name + "', tasks=" + tasks.size() + ", manager='" + projectManager + "'}";
    }
}