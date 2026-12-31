package academy.fiveletters.mandatory.mr3;

import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.fiveletters.Main;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: меню и режим автопроверки. */
@DisplayName("MR3. Меню и детерминированный режим")
class MenuTest {

    private String runMain(String[] args, String... inputs) {
        InputStream origIn = System.in;
        PrintStream origOut = System.out;
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            String inputData = String.join("\n", inputs) + "\n";
            System.setIn(new ByteArrayInputStream(inputData.getBytes()));
            System.setOut(new PrintStream(out));

            Main.main(args);
            return out.toString();
        } finally {
            System.setIn(origIn);
            System.setOut(origOut);
        }
    }

    @Test
    @DisplayName("Некорректный пункт меню не роняет программу")
    void invalidMenuChoiceDoesNotCrash() {
        String output = runMain(new String[0], "999", "abc", "2");

        assertTrue(output.contains("Некорректный выбор"));
    }

    @Test
    @DisplayName("Можно сыграть несколько партий подряд без перезапуска")
    void severalGamesInARow() {
        String output = runMain(new String[] {"--answer", "озеро"}, "1", "озеро", "1", "озеро", "2");

        long winCount = output.lines().filter(line -> line.contains("Победа!")).count();
        assertTrue(winCount >= 2);
    }

    @Test
    @DisplayName("Детерминированный режим даёт предсказуемый вывод для автопроверки")
    void deterministicModeProducesPredictableOutput() {
        String output = runMain(new String[] {"--answer", "озеро"}, "1", "озеро", "2");

        assertTrue(output.contains("Победа!"));
        assertTrue(output.contains("1") && output.contains("попытк"));
    }
}
