package workshop.task_2_1;

import java.util.HashSet;
import java.util.Set;

/**
 * Created by olenasyrota on 6/28/16.
 */
/**
 * клас Developer представляє розробника із набором мов програмування
 */
public class Developer {

    private String name;
    private Set<String> languages;

    public Developer(String name) {
        this.languages = new HashSet<>(); // ініціалізація порожнього набору мов
        this.name = name;
    }
    //додає мову програмування до набору мов розробника
    public void add(String language) {
        this.languages.add(language);
    }
    //повертає набір мов програмування розробника
    public Set<String> getLanguages() {
        return languages;
    }
}
