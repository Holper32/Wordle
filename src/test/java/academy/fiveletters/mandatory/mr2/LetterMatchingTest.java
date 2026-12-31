package academy.fiveletters.mandatory.mr2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.fiveletters.GameService;
import academy.fiveletters.GameSession;
import academy.fiveletters.GuessResult;
import academy.fiveletters.LetterStatus;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: раскраска букв. */
@DisplayName("MR2. Проверка букв")
class LetterMatchingTest {

    private final GameService gameService = new GameService();
    private final List<String> dictionary = List.of("озеро", "арбуз", "сорок", "оооом", "aaaaa");

    @Test
    @DisplayName("Базовый случай: загадано \"озеро\", ввод \"арбуз\" -> ❌🟡❌❌🟡")
    void basicCase() {
        GameSession gameSession = new GameSession("озеро", 6);
        List<LetterStatus> letterStatuses = List.of(
                LetterStatus.WRONG,
                LetterStatus.MISPLACED,
                LetterStatus.WRONG,
                LetterStatus.WRONG,
                LetterStatus.MISPLACED);
        GuessResult guessResult = gameService.applyGuess(gameSession, "арбуз", dictionary);
        assertEquals(letterStatuses, guessResult.letterStatuses());
    }

    @Test
    @DisplayName("Полное совпадение: загадано \"озеро\", ввод \"озеро\" -> ✅✅✅✅✅")
    void exactMatch() {
        GameSession gameSession = new GameSession("озеро", 6);
        List<LetterStatus> letterStatuses = List.of(
                LetterStatus.CORRECT,
                LetterStatus.CORRECT,
                LetterStatus.CORRECT,
                LetterStatus.CORRECT,
                LetterStatus.CORRECT);
        GuessResult guessResult = gameService.applyGuess(gameSession, "озеро", dictionary);
        assertEquals(letterStatuses, guessResult.letterStatuses());
    }

    @Test
    @DisplayName("Повторяющиеся буквы: загадано \"сорок\", ввод \"оооом\" -> ❌✅❌✅❌")
    void repeatedLettersAreNotDoubleCounted() {
        GameSession gameSession = new GameSession("сорок", 6);
        List<LetterStatus> letterStatuses = List.of(
                LetterStatus.WRONG, LetterStatus.CORRECT, LetterStatus.WRONG, LetterStatus.CORRECT, LetterStatus.WRONG);
        GuessResult guessResult = gameService.applyGuess(gameSession, "оооом", dictionary);
        assertEquals(letterStatuses, guessResult.letterStatuses());
    }

    @Test
    @DisplayName("Ни одна буква не подошла: все позиции ❌")
    void noMatchingLetters() {
        GameSession gameSession = new GameSession("озеро", 6);
        List<LetterStatus> letterStatuses = List.of(
                LetterStatus.WRONG, LetterStatus.WRONG, LetterStatus.WRONG, LetterStatus.WRONG, LetterStatus.WRONG);
        GuessResult guessResult = gameService.applyGuess(gameSession, "aaaaa", dictionary);
        assertEquals(letterStatuses, guessResult.letterStatuses());
    }
}
