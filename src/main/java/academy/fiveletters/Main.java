package academy.fiveletters;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Точка входа в игру «5 букв». */
public final class Main {

    private static final Logger LOG = LoggerFactory.getLogger(Main.class);
    private static final int MAX_ATTEMPTS = 6;
    private static final String DEFAULT_DICTIONARY_PATH = "dictionary.txt";

    private Main() {}

    public static void main(String[] args) {
        LOG.debug("Аргументы запуска: {}", String.join(" ", args));

        DictionaryRepository dictionaryRepository = new DictionaryRepository();
        List<String> dictionary = dictionaryRepository.loadDictionary(DEFAULT_DICTIONARY_PATH);
        GameService gameService = new GameService();

        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        String cliAnswer = "";
        String cliGuess = "";
        long cliSeed = System.currentTimeMillis();

        for (int i = 0; i < args.length - 1; i++) {
            if ("--answer".equals(args[i])) {
                cliAnswer = args[i + 1];
            } else if ("--seed".equals(args[i])) {
                try {
                    cliSeed = Long.parseLong(args[i + 1]);
                } catch (NumberFormatException e) {
                    LOG.warn("Ошибка формата --seed: {}", args[i + 1]);
                }
            } else if ("--guess".equals(args[i])) {
                cliGuess = args[i + 1];
            }
        }
        if (!cliAnswer.isBlank() && !cliGuess.isBlank()) {
            GameSession session = new GameSession(cliAnswer, MAX_ATTEMPTS);
            GuessResult result = gameService.applyGuess(session, cliGuess, dictionary);
            System.out.println(formatStatuses(result.letterStatuses()));
            return;
        }

        while (true) {
            printMenu();
            if (!scanner.hasNextLine()) {
                break;
            }
            String choice = scanner.nextLine().trim();

            if ("2".equals(choice)) {
                break;
            } else if ("1".equals(choice)) {
                playGame(scanner, gameService, dictionary, cliSeed, cliAnswer);
            } else {
                System.out.println("Некорректный выбор. Введите 1 или 2.");
            }
        }
    }

    private static void playGame(
            Scanner scanner, GameService gameService, List<String> dictionary, long seed, String answer) {
        GameSession session;
        if (!answer.isBlank()) {
            session = new GameSession(answer, MAX_ATTEMPTS);
        } else {
            session = gameService.startGame(dictionary, MAX_ATTEMPTS, seed);
        }

        while (session.getStatus() == GameStatus.IN_PROGRESS) {
            System.out.print("Ввод: ");
            String input = scanner.nextLine();
            try {
                GuessResult result = gameService.applyGuess(session, input, dictionary);

                System.out.println(formatStatuses(result.letterStatuses()) + " " + result.guess());

                if (session.getStatus() == GameStatus.IN_PROGRESS) {
                    int remaining = session.getMaxAttempts() - session.getAttemptsUsed();
                    System.out.println("Осталось попыток: " + remaining);
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка ввода: " + e.getMessage());
            }
        }

        if (session.getStatus() == GameStatus.WIN) {
            System.out.println("Победа! Слово угадано за " + session.getAttemptsUsed() + " попытки");
        } else {
            System.out.println("Неудача. Загаданное слово: " + session.getAnswer());
        }
    }

    private static String formatStatuses(List<LetterStatus> statuses) {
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

    private static void printMenu() {
        System.out.println("\n--- Меню ---");
        System.out.println("1. Новая игра");
        System.out.println("2. Выход");
        System.out.print("Выберите пункт: ");
    }
}
