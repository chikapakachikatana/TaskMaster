import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TaskManager {
    private Map<String, Project> projects;
    private List<String> activityLog;

    public TaskManager() {
        this.projects = new HashMap<>();
        this.activityLog = new ArrayList<>();
    }


    public void addProject(Project project) {
        if (projects.containsKey(project.getName())) {
            System.out.println("Проект \"" + project.getName() + "\" уже существует");
            return;
        }
        projects.put(project.getName(), project);
        activityLog.add("Добавлен проект: " + project.getName());
        System.out.println("Проект \"" + project.getName() + "\" добавлен в систему");
    }

    public boolean removeProject(String name) {
        if (projects.containsKey(name)) {
            projects.remove(name);
            activityLog.add("Удален проект: " + name);
            System.out.println("Проект \"" + name + "\" удален из системы");
            return true;
        }
        System.out.println("Проект \"" + name + "\" не найден");
        return false;
    }

    public Project getProject(String name) {
        return projects.get(name);
    }

    public List<Project> getAllProjects() {
        return new ArrayList<>(projects.values());
    }


    public void addTaskToProject(String projectName, Task task) {
        Project project = projects.get(projectName);
        if (project != null) {
            project.addTask(task);
            activityLog.add("Добавлена задача \"" + task.getTitle() + "\" в проект \"" + projectName + "\"");
        } else {
            System.out.println("Проект \"" + projectName + "\" не найден");
        }
    }

    public boolean removeTaskFromProject(String projectName, String taskTitle) {
        Project project = projects.get(projectName);
        if (project != null) {
            if (project.removeTask(taskTitle)) {
                activityLog.add("Удалена задача \"" + taskTitle + "\" из проекта \"" + projectName + "\"");
                return true;
            }
        } else {
            System.out.println("Проект \"" + projectName + "\" не найден");
        }
        return false;
    }


    public List<Task> findTasksByStatus(TaskStatus status) {
        List<Task> foundTasks = new ArrayList<>();
        for (Project project : projects.values()) {
            for (Task task : project.getTasks()) {
                if (task.getStatus() == status) {
                    foundTasks.add(task);
                }
            }
        }
        return foundTasks;
    }

    public List<Task> findTasksByAssignee(String assignee) {
        List<Task> foundTasks = new ArrayList<>();
        for (Project project : projects.values()) {
            for (Task task : project.getTasks()) {
                if (task.getAssignee() != null && task.getAssignee().equals(assignee)) {
                    foundTasks.add(task);
                }
            }
        }
        return foundTasks;
    }

    public List<Task> findOverdueTasks() {
        List<Task> overdueTasks = new ArrayList<>();
        for (Project project : projects.values()) {
            for (Task task : project.getTasks()) {
                if (task.isOverdue()) {
                    overdueTasks.add(task);
                }
            }
        }
        return overdueTasks;
    }


    public void showProjectStats(String projectName) {
        Project project = projects.get(projectName);
        if (project != null) {
            Project.ProjectStats stats = new Project.ProjectStats(project);
            System.out.println(stats);
        } else {
            System.out.println("Проект \"" + projectName + "\" не найден");
        }
    }

    public void showOverallStats() {
        Project[] projectArray = projects.values().toArray(new Project[0]);
        System.out.println(Project.ProjectStats.getOverallStats(projectArray));
    }

    public void showActivityLog() {
        System.out.println("Журнал действий:");
        for (int i = 0; i < activityLog.size(); i++) {
            System.out.println((i + 1) + ". " + activityLog.get(i));
        }
    }

    public void showAllProjectsInfo() {
        System.out.println("=== Информация о всех проектах ===");
        for (Project project : projects.values()) {
            System.out.println(project);
            System.out.println("Количество задач: " + project.getTasks().size());
            if (!project.getTasks().isEmpty()) {
                System.out.println("Первые 3 задачи:");
                int count = 0;
                for (Task task : project.getTasks()) {
                    if (count >= 3) break;
                    System.out.println("  - " + task);
                    count++;
                }
            }
            System.out.println();
        }
    }

    @Override
    public String toString() {
        return "TaskManager{projects=" + projects.size() + ", activities=" + activityLog.size() + "}";
    }
}