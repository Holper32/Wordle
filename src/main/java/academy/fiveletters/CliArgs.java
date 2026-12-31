package academy.fiveletters;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public record CliArgs(String answer, long seed, String guess) {

    private static final Logger LOG = LoggerFactory.getLogger(CliArgs.class);

    public static CliArgs parse(String[] args) {

        String cliAnswer = "";
        String cliGuess = "";
        long cliSeed = System.currentTimeMillis();

        for (int i = 0; i < args.length - 1; i++) {
            if ("--answer".equals(args[i])) {
                cliAnswer = args[i + 1];
            } else if ("--seed".equals(args[i])) {
                try {
                    cliSeed = Long.parseLong(args[i + 1]);
                } catch (NumberFormatException e) {
                    LOG.warn("Ошибка формата --seed: {}", args[i + 1]);
                }
            } else if ("--guess".equals(args[i])) {
                cliGuess = args[i + 1];
            }
        }
        return new CliArgs(cliAnswer, cliSeed, cliGuess);
    }

    public boolean isSingleGuessMode() {
        return !answer.isBlank() && !guess.isBlank();
    }
}
