package academy.fiveletters.mandatory.mr1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.fiveletters.DictionaryRepository;
import academy.fiveletters.GameService;
import academy.fiveletters.GameSession;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: одинаковый seed обязан давать одинаковое загаданное слово. */
@DisplayName("MR1. Воспроизводимость по seed")
class SeedTest {

    private final int maxAttempts = 6;
    private final long defaultSeed = 42L;

    @Test
    @DisplayName("Одинаковый seed даёт одинаковое загаданное слово")
    void sameSeedProducesSameAnswer() {
        DictionaryRepository dictionaryRepository = new DictionaryRepository();
        GameService gameService = new GameService();

        List<String> dictionary = dictionaryRepository.loadDictionary("dictionary.txt");

        GameSession gameSession1 = gameService.startGame(dictionary, maxAttempts, defaultSeed);
        GameSession gameSession2 = gameService.startGame(dictionary, maxAttempts, defaultSeed);

        assertEquals(gameSession1.getAnswer(), gameSession2.getAnswer());
    }

    @Test
    @DisplayName("Разные seed'ы дают разные слова хотя бы иногда")
    void differentSeedsProduceDifferentAnswers() {
        DictionaryRepository dictionaryRepository = new DictionaryRepository();
        GameService gameService = new GameService();

        List<String> dictionary = dictionaryRepository.loadDictionary("dictionary.txt");

        GameSession firstSession = gameService.startGame(dictionary, maxAttempts, 0L);
        String firstAnswer = firstSession.getAnswer();

        boolean foundDifferentWord = false;

        for (long seed = 1L; seed <= 20L; seed++) {
            GameSession nextSession = gameService.startGame(dictionary, maxAttempts, seed);
            if (!firstAnswer.equals(nextSession.getAnswer())) {
                foundDifferentWord = true;
                break;
            }
        }

        assertTrue(foundDifferentWord, "Разные seed должны вызывать выбор разных слов хотя бы иногда");
    }
}
