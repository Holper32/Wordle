package academy.fiveletters.mandatory.mr2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import academy.fiveletters.GameService;
import academy.fiveletters.GameSession;
import academy.fiveletters.GameStatus;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: завершение партии. */
@DisplayName("MR2. Победа и поражение")
class GameOutcomeTest {

    private final GameService gameService = new GameService();
    private final List<String> dictionary = List.of("озеро", "арбуз");

    @Test
    @DisplayName("Угаданное слово переводит сессию в статус WIN")
    void correctGuessWinsTheGame() {
        GameSession gameSession = new GameSession("озеро", 6);
        gameService.applyGuess(gameSession, "озеро", dictionary);
        assertEquals(gameSession.getStatus(), GameStatus.WIN);
    }

    @Test
    @DisplayName("После 6 неудачных попыток сессия переходит в статус LOSE")
    void sixFailedAttemptsLoseTheGame() {
        GameSession gameSession = new GameSession("озеро", 6);
        for (int i = 0; i < 6; i++) {
            gameService.applyGuess(gameSession, "арбуз", dictionary);
        }
        assertEquals(gameSession.getStatus(), GameStatus.LOSE);
    }

    @Test
    @DisplayName("При поражении показывается загаданное слово")
    void answerIsRevealedOnLoss() {
        GameSession session = new GameSession("озеро", 6);

        for (int i = 0; i < 6; i++) {
            gameService.applyGuess(session, "арбуз", dictionary);
        }
        assertEquals(GameStatus.LOSE, session.getStatus());
        assertEquals("озеро", session.getAnswer());
    }

    @Test
    @DisplayName("Завершённая партия больше не принимает попытки")
    void finishedGameRejectsFurtherGuesses() {
        GameSession session = new GameSession("озеро", 6);

        gameService.applyGuess(session, "озеро", dictionary);

        assertThrows(IllegalStateException.class, () -> gameService.applyGuess(session, "арбуз", dictionary));
    }
}
