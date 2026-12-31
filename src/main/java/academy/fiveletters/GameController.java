package academy.fiveletters;

import java.util.List;
import java.util.Scanner;

public class GameController {

    private static final int MAX_ATTEMPTS = 6;
    private static final String DEFAULT_DICTIONARY_PATH = "dictionary.txt";

    private final GameService gameService;
    private final DictionaryRepository dictionaryRepository;
    private final Scanner scanner;

    public GameController(GameService gameService, DictionaryRepository dictionaryRepository, Scanner scanner) {
        this.gameService = gameService;
        this.dictionaryRepository = dictionaryRepository;
        this.scanner = scanner;
    }

    public void start(CliArgs args) {
        List<String> dictionary = dictionaryRepository.loadDictionary(DEFAULT_DICTIONARY_PATH);

        if (args.isSingleGuessMode()) {
            processSingleGuess(args, dictionary);
        } else {
            runInteractiveMenu(args, dictionary);
        }
    }

    private void processSingleGuess(CliArgs args, List<String> dictionary) {
        GameSession session = new GameSession(args.answer(), MAX_ATTEMPTS);
        GuessResult result = gameService.applyGuess(session, args.guess(), dictionary);
        System.out.println(ConsoleUi.formatStatuses(result.letterStatuses()));
    }

    private void runInteractiveMenu(CliArgs args, List<String> dictionary) {
        while (true) {
            ConsoleUi.printMenu();
            if (!scanner.hasNextLine()) {
                break;
            }
            String choice = scanner.nextLine().trim();

            if ("2".equals(choice)) {
                break;
            } else if ("1".equals(choice)) {
                playGame(args, dictionary);
            } else {
                System.out.println("Некорректный выбор. Введите 1 или 2.");
            }
        }
    }

    private void playGame(CliArgs args, List<String> dictionary) {
        GameSession session;
        if (!args.answer().isBlank()) {
            session = new GameSession(args.answer(), MAX_ATTEMPTS);
        } else {
            session = gameService.startGame(dictionary, MAX_ATTEMPTS, args.seed());
        }

        while (session.getStatus() == GameStatus.IN_PROGRESS) {
            System.out.print("Ввод: ");
            String input = scanner.nextLine();
            try {
                GuessResult result = gameService.applyGuess(session, input, dictionary);

                System.out.println(ConsoleUi.formatStatuses(result.letterStatuses()) + " " + result.guess());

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
}
