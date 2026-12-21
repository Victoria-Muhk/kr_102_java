import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        TaskBoard board = new TaskBoard();

        Task t1 = new Task(1, "Решить 5 задач по алгоритмам", "Инсаф", 5, false);
        Task t2 = new Task(2, "Повторить теорию по ООП", "Вика", 4, true);
        Task t3 = new Task(3, "Подготовить шпаргалки", "Инсаф", 3, false);
        Task t4 = new Task(4, "Пройти пробный тест по Java", "Вика", 5, false);
        Task t5 = new Task(5, "Разобрать ошибки с прошлой контрольной", "Инсаф", 4, false);

        board.add(t1);
        board.add(t2);
        board.add(t3);
        board.add(t4);
        board.add(t5);

        System.out.println("Поиск по ID 1: " + board.findById(1).get().getTitle());
        System.out.println("Удаление ID 2: " + board.remove(2));
        System.out.println("Всего задач: " + board.getAll().size());
        System.out.println("Открытые задачи Инсафа: " + board.openTitlesFor("Инсаф"));

        Map<String, List<Task>> grouped = board.groupByAssignee();
        System.out.println("Группировка по исполнителю:");
        for (Map.Entry<String, List<Task>> entry : grouped.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue().size() + " задач");
        }

        System.out.println("\nОбработка ошибок: ");

        try {
            new Task(0, "", "Инсаф", 6, false);
        } catch (IllegalArgumentException e) {
            System.out.println("Поймали (неверные данные): " + e.getMessage());
        }

        try {
            board.add(new Task(1, "Дубликат задачи", "Вика", 1, false));
        } catch (IllegalArgumentException e) {
            System.out.println("Поймали (дубликат): " + e.getMessage());
        }
    }
}