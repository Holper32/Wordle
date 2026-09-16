package academy.fiveletters;

import java.util.List;
import java.util.Random;

public class GameService {
    public GameSession startGame(List<String> dictionary, int maxAttempts, long seed) {
        if (dictionary.isEmpty()) {
            throw new IllegalArgumentException("Словарь не может быть пустым");
        }

        Random random = new Random(seed);
        int randomIndex = random.nextInt(dictionary.size());

        return new GameSession(dictionary.get(randomIndex), maxAttempts);
    }
}
