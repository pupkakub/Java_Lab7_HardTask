package workshop.task_1_2;

import java.util.stream.LongStream;

public class Factorial {
    /**
     * метод factorial обчислює факторіал числа у нерекурсивний спосіб.
     * @param i - число, для якого обчислюється факторіал
     * @return факторіал числа i
     */

    public static long factorial(long i) {
        // перевірка на негативне число, факторіал визначений тільки для i >= 0
        if (i < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        }
        // для 0! та 1! повертаємо 1
        if (i == 0 || i == 1) {
            return 1;
        }
        // використання LongStream.iterate та Stream.reduce для обчислення факторіалу
        return LongStream.iterate(1, n -> n + 1) // створення послідовності чисел від 1 до i
                .limit(i) // обмеження потоку до i елементів
                .reduce(1, (a, b) -> a * b); // множення всіх елементів потоку і отримання результату
    }
}