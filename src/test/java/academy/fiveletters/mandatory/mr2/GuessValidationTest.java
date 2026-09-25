package academy.fiveletters.mandatory.mr2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import academy.fiveletters.GameService;
import academy.fiveletters.GameSession;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/** Обязательные тесты: валидация ввода. */
@DisplayName("MR2. Валидация ввода")
class GuessValidationTest {

    private final GameService gameService = new GameService();
    private final List<String> dictionary = List.of("озеро", "арбуз", "сорок");

    @ParameterizedTest
    @ValueSource(strings = {"дом", "домики", ""})
    @DisplayName("Слово не из 5 букв отклоняется: \"{0}\"")
    void wordOfWrongLengthIsRejected(String guess) {
        GameSession gameSession = new GameSession("озеро", 6);
        assertThrows(IllegalArgumentException.class, () -> gameService.applyGuess(gameSession, guess, dictionary));
    }

    @ParameterizedTest
    @ValueSource(strings = {"дом12", "дом!!", "до ма"})
    @DisplayName("Ввод с не-буквами отклоняется: \"{0}\"")
    void nonLetterInputIsRejected(String guess) {
        GameSession session = new GameSession("озеро", 6);

        assertThrows(IllegalArgumentException.class, () -> gameService.applyGuess(session, guess, dictionary));
    }

    @Test
    @DisplayName("Слово, которого нет в словаре, отклоняется")
    void wordOutsideDictionaryIsRejected() {
        GameSession session = new GameSession("озеро", 6);

        assertThrows(IllegalArgumentException.class, () -> gameService.applyGuess(session, "питон", dictionary));
    }

    @Test
    @DisplayName("Некорректный ввод не тратит попытку")
    void invalidInputDoesNotConsumeAttempt() {
        GameSession session = new GameSession("озеро", 6);

        assertThrows(IllegalArgumentException.class, () -> gameService.applyGuess(session, "12345", dictionary));
        assertEquals(0, session.getAttemptsUsed());
    }

    @Test
    @DisplayName("Ввод не зависит от регистра: \"ОЗЕРО\" и \"озеро\" обрабатываются одинаково")
    void inputIsCaseInsensitive() {
        GameSession sessionLower = new GameSession("озеро", 6);
        GameSession sessionUpper = new GameSession("озеро", 6);
        gameService.applyGuess(sessionLower, "ОЗЕРО", dictionary);
        gameService.applyGuess(sessionUpper, "озеро", dictionary);
        assertEquals(sessionLower.getStatus(), sessionUpper.getStatus());
    }
}
