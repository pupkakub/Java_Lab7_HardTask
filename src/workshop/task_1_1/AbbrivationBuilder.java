package workshop.task_1_1;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class AbbrivationBuilder {
    /**
     * метод build будує скорочення з першої літери кожного слова зі списку.
     * @param list - список рядків (слов)
     * @return рядок, що складається з перших літер кожного слова
     */

    public static String build(List<String> list) {
        // перевірка на null або порожній список, щоб уникнути помилок
        if (list == null || list.isEmpty()) {
            return "";
        }
        // використання StringBuilder для ефективного конструювання рядка
        StringBuilder sb = new StringBuilder();
        
         // обробка списку за допомогою Stream API
        list.stream()
            .filter(Objects::nonNull) // відсікаємо null-елементи
            .filter(s -> !s.isEmpty())  // відсікаємо порожні рядки
            .forEach(word -> sb.append(word.charAt(0))); // додаємо першу літеру до StringBuilder
        
        // повертаємо отриманий рядок-скорочення
        return sb.toString();
    }
}