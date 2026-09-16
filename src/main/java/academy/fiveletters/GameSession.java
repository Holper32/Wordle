package academy.fiveletters;

import java.util.ArrayList;
import java.util.List;

public class GameSession {

    private static final int WORD_LENGTH = 5;

    private final String answer;
    private final int maxAttempts;
    private int attemptsUsed;
    private final List<String> attemptsHistory;
    private GameStatus status;

    public GameSession(String answer, int maxAttempts) {
        if (maxAttempts <= 0) {
            throw new IllegalArgumentException("Максимально количество попыток должно быть больше 0");
        }
        if (answer == null || answer.trim().length() != WORD_LENGTH) {
            throw new IllegalArgumentException("Загаданное слово должно состоять ровно из 5 букв");
        }
        this.answer = answer.toLowerCase();
        this.maxAttempts = maxAttempts;
        this.attemptsUsed = 0;
        this.attemptsHistory = new ArrayList<>();
        this.status = GameStatus.IN_PROGRESS;
    }

    public void registerAttempt(String guess) {
        if (status != GameStatus.IN_PROGRESS) {
            throw new IllegalArgumentException("Игра уже завершена");
        }
        attemptsUsed++;
        attemptsHistory.add(guess);
    }

    public String getAnswer() {
        return answer;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public int getAttemptsUsed() {
        return attemptsUsed;
    }

    public List<String> getAttemptsHistory() {
        return attemptsHistory;
    }

    public GameStatus getStatus() {
        return status;
    }

    public void setStatus(GameStatus status) {
        this.status = status;
    }
}
