package academy.fiveletters.mandatory.mr1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.fiveletters.DictionaryRepository;
import academy.fiveletters.GameService;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: словарь. */
@DisplayName("MR1. Словарь")
class DictionaryTest {

    @Test
    @DisplayName("Словарь содержит не меньше 50 слов")
    void dictionaryContainsAtLeastFiftyWords() {
        DictionaryRepository dictionaryRepository = new DictionaryRepository();
        List<String> dictionary = dictionaryRepository.loadDictionary("dictionary.txt");
        assertTrue(dictionary.size() > 50);
    }

    @Test
    @DisplayName("Все слова словаря состоят ровно из 5 букв")
    void allWordsAreExactlyFiveLettersLong() {
        DictionaryRepository dictionaryRepository = new DictionaryRepository();
        List<String> dictionary = dictionaryRepository.loadDictionary("dictionary.txt");
        for (String word : dictionary) {
            assertEquals(5, word.length(), "Слово '" + word + "' должно состоять ровно из 5 букв");
        }
    }

    @Test
    @DisplayName("Пустой словарь приводит к ошибке, а не к запуску игры без слова")
    void emptyDictionaryIsRejected() {
        GameService gameService = new GameService();
        List<String> emptyDictionary = List.of();
        assertThrows(IllegalArgumentException.class, () -> gameService.startGame(emptyDictionary, 2, 3));
    }
}
