import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация системы управления задачами TaskMaster ===\n");


        TaskManager taskManager = new TaskManager();


        Project project1 = new Project("Веб-разработка", "Разработка корпоративного веб-сайта", "Иван Иванов");
        Project project2 = new Project("Мобильное приложение", "Разработка мобильного приложения для клиентов", "Петр Петров");


        taskManager.addProject(project1);
        taskManager.addProject(project2);
        System.out.println();


        Task task1 = new Task("Дизайн главной страницы", "Разработать макет главной страницы", LocalDate.of(2026, 7, 15));
        Task task2 = new Task("Разработка бэкенда", "Создать REST API для взаимодействия с базой данных", LocalDate.of(2026, 8, 1));
        Task task3 = new Task("Тестирование", "Провести интеграционное тестирование всех модулей", LocalDate.of(2026, 8, 15));
        Task task4 = new Task("Развертывание", "Настроить сервер и развернуть приложение", LocalDate.of(2026, 9, 1));


        Task task5 = new Task("Дизайн интерфейса", "Разработать UI/UX дизайн для мобильного приложения", LocalDate.of(2026, 8, 15));
        Task task6 = new Task("Разработка клиента", "Создать нативную часть приложения для Android", LocalDate.of(2026, 9, 15));


        taskManager.addTaskToProject("Веб-разработка", task1);
        taskManager.addTaskToProject("Веб-разработка", task2);
        taskManager.addTaskToProject("Веб-разработка", task3);
        taskManager.addTaskToProject("Веб-разработка", task4);
        taskManager.addTaskToProject("Мобильное приложение", task5);
        taskManager.addTaskToProject("Мобильное приложение", task6);
        System.out.println();


        System.out.println("=== Демонстрация методов управления задачами ===");
        task1.assign();
        task1.setAssignee("Анна Смирнова");
        task1.assign();
        task1.start();
        task1.complete();
        System.out.println();


        System.out.println("=== Демонстрация сортировки задач ===");
        System.out.println("Задачи до сортировки:");
        project1.getTasks().forEach(System.out::println);
        System.out.println();

        System.out.println("Сортировка по названию:");
        project1.sortTasksByTitle();
        project1.getTasks().forEach(System.out::println);
        System.out.println();

        System.out.println("Сортировка по сроку выполнения:");
        project1.sortTasksByDueDate();
        project1.getTasks().forEach(System.out::println);
        System.out.println();


        System.out.println("=== Демонстрация статистики ===");
        Project.ProjectStats stats1 = new Project.ProjectStats(project1);
        System.out.println(stats1);
        System.out.println();


        System.out.println("=== Демонстрация поиска задач ===");
        System.out.println("Задачи со статусом TODO:");
        taskManager.findTasksByStatus(TaskStatus.TODO).forEach(System.out::println);
        System.out.println();

        System.out.println("Просроченные задачи:");
        taskManager.findOverdueTasks().forEach(System.out::println);
        System.out.println();


        System.out.println("=== Демонстрация методов TaskManager ===");
        System.out.println("Информация о всех проектах:");
        taskManager.showAllProjectsInfo();
        System.out.println();

        System.out.println("Общая статистика:");
        taskManager.showOverallStats();
        System.out.println();

        System.out.println("Журнал действий:");
        taskManager.showActivityLog();
        System.out.println();


        System.out.println("=== Демонстрация пакетной обработки задач ===");
        System.out.println("Начинаем все задачи в проекте \"Веб-разработка\":");
        project1.start();
        System.out.println();
        System.out.println("Завершаем все задачи в проекте \"Веб-разработка\":");
        project1.complete();
        System.out.println();


        System.out.println("=== Финальная статистика ===");
        Project.ProjectStats finalStats = new Project.ProjectStats(project1);
        System.out.println(finalStats);
    }
}