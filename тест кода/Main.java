public class Main {
    public static void main(String[] args) {
        System.out.println("=== ЗАПУСК ВСЕХ ТЕСТОВ ПРОЕКТА ===");

        // 1. Запускаем тесты фигур
        PieceTest.run();

        // 2. Запускаем тесты игрового поля
        BoardTest.run();

        // 3. Запускаем тесты менеджера игры
        GameManagerTest.run();

        // 4. Выводим красивый финальный отчет в консоль
        TestRunner.printSummary();
    }
}