package academy.fiveletters;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Точка входа в игру «5 букв». */
public final class Main {

    private static final Logger LOG = LoggerFactory.getLogger(Main.class);

    private Main() {}

    public static void main(String[] args) {
        LOG.debug("Аргументы запуска: {}", String.join(" ", args));
        CliArgs cliArgs = CliArgs.parse(args);

        GameService gameService = new GameService();
        DictionaryRepository dictionaryRepository = new DictionaryRepository();
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        GameController controller = new GameController(gameService, dictionaryRepository, scanner);
        controller.start(cliArgs);
    }
}
