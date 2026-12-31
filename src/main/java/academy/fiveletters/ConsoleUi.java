package academy.fiveletters;

import java.util.List;

public final class ConsoleUi {
    private ConsoleUi() {}

    public static String formatStatuses(List<LetterStatus> statuses) {
        StringBuilder sb = new StringBuilder();
        for (LetterStatus status : statuses) {
            switch (status) {
                case CORRECT -> sb.append("✅");
                case MISPLACED -> sb.append("🟡");
                case WRONG -> sb.append("❌");
            }
        }
        return sb.toString();
    }

    public static void printMenu() {
        System.out.println("\n--- Меню ---");
        System.out.println("1. Новая игра");
        System.out.println("2. Выход");
        System.out.print("Выберите пункт: ");
    }
}
