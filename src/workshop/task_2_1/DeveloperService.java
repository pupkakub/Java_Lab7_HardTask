package workshop.task_2_1;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class DeveloperService {
    /**
     * Метод getLanguages повертає список всіх мов, якими володіють розробники команди.
     * @param team - список розробників
     * @return список унікальних мов програмування
     */

    public static List<String> getLanguages(List<Developer> team) {
        // якщо список команди null, повертаємо порожній список
        if (team == null) {
            return List.of();
        }
        // ств потік розробників
        return team.stream()
           .map(Developer::getLanguages) // отримуємо набір мов кожного розробника 
           .flatMap(Set::stream)         // розгортаємо потік наборів у потік мов
           .distinct() // видаляємо дублікати
           .collect(Collectors.toList());    // збираємо результати у список    
    }
}