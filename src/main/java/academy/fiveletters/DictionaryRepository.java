package academy.fiveletters;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class DictionaryRepository {

    private static final int WORD_LENGTH = 5;
    private static final int MIN_DICTIONARY_SIZE = 50;

    public List<String> loadDictionary(String resourcePath) {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(resourcePath);
        if (inputStream == null) {
            throw new IllegalArgumentException("Файл словаря не найден: " + resourcePath);
        }

        List<String> words = new ArrayList<>();

        try (BufferedReader bufferedReader =
                new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                line = line.trim();

                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                if (line.length() != WORD_LENGTH) {
                    throw new IllegalArgumentException("Длина слова должна быть 5 букв: " + line);
                }

                words.add(line.toLowerCase());
            }
        } catch (IOException e) {
            throw new RuntimeException("ошибка чтения файла", e);
        }

        if (words.size() < MIN_DICTIONARY_SIZE) {
            throw new IllegalArgumentException("Словарь должен содержать не менее 50 слов");
        }
        return words;
    }
}
