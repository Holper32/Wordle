package academy.fiveletters;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class GameService {

    private static final int WORD_LENGTH = 5;

    public GameSession startGame(List<String> dictionary, int maxAttempts, long seed) {
        if (dictionary.isEmpty()) {
            throw new IllegalArgumentException("Словарь не может быть пустым");
        }

        Random random = new Random(seed);
        int randomIndex = random.nextInt(dictionary.size());

        return new GameSession(dictionary.get(randomIndex), maxAttempts);
    }

    public GuessResult applyGuess(GameSession session, String rawGuess, List<String> dictionary) {
        if (session.getStatus() != GameStatus.IN_PROGRESS) {
            throw new IllegalStateException("Игра уже завершена");
        }

        String guess = rawGuess.trim().toLowerCase();

        if (guess.length() != WORD_LENGTH) {
            throw new IllegalArgumentException("Слово должно состоять ровно из 5 букв");
        }

        if (!isOnlyLetters(guess)) {
            throw new IllegalArgumentException("Слово должно содержать только буквы");
        }

        if (dictionary == null || !dictionary.contains(guess)) {
            throw new IllegalArgumentException("Словарный запас не содержит слова: " + guess);
        }

        List<LetterStatus> statuses = evaluateGuess(session.getAnswer(), guess);

        session.registerAttempt(guess);

        boolean isWin = statuses.stream().allMatch(status -> status == LetterStatus.CORRECT);
        if (isWin) {
            session.setStatus(GameStatus.WIN);
        } else if (session.getAttemptsUsed() >= session.getMaxAttempts()) {
            session.setStatus(GameStatus.LOSE);
        }

        return new GuessResult(guess, statuses);
    }

    private boolean isOnlyLetters(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isLetter(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private List<LetterStatus> evaluateGuess(String answer, String guess) {
        LetterStatus[] result = new LetterStatus[WORD_LENGTH];
        Map<Character, Integer> letterCount = new HashMap<>();

        for (int i = 0; i < WORD_LENGTH; i++) {
            char c = answer.charAt(i);
            letterCount.put(c, letterCount.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < WORD_LENGTH; i++) {
            char gChar = guess.charAt(i);
            char aChar = answer.charAt(i);
            if (gChar == aChar) {
                result[i] = LetterStatus.CORRECT;
                letterCount.put(gChar, letterCount.getOrDefault(gChar, 0) - 1);
            }
        }

        for (int i = 0; i < WORD_LENGTH; i++) {
            if (result[i] != null) {
                continue;
            }

            char gChar = guess.charAt(i);
            int available = letterCount.getOrDefault(gChar, 0);

            if (available > 0) {
                result[i] = LetterStatus.MISPLACED;
                letterCount.put(gChar, available - 1);
            } else {
                result[i] = LetterStatus.WRONG;
            }
        }
        return List.of(result);
    }
}
