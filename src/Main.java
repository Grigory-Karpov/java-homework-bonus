public class Main {
    public static void main(String[] args) {
        // Исходные данные
        int initialBalance = 100;
        int topUpAmount = 1100;
        int bonus = 0;

        // Проверяем, нужно ли начислять бонус
        if (topUpAmount > 1000) {
            bonus = topUpAmount / 100;
        }

        // Рассчитываем итоговый баланс
        int finalBalance = initialBalance + topUpAmount + bonus;

        // Вывод результата
        System.out.println("Итоговый баланс: " + finalBalance + " руб.");
        System.out.println("Начисленный бонус: " + bonus + " руб.");
    }
}