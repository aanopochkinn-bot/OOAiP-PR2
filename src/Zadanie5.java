import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

// Задание 5: сравнить по скорости ArrayList и LinkedList на операциях
// добавления, вставки, удаления и поиска. Время меряем через System.nanoTime().
public class Zadanie5 {

    static final int N = 100_000;   // сколько элементов в списке

    // Прогоняем одни и те же операции на переданном списке и печатаем время каждой.
    static void test(String name, List<Integer> list) {
        System.out.println(name + ":");

        long start = System.nanoTime();
        for (int i = 0; i < N; i++) list.add(i);                 // добавление в конец
        print("добавление в конец (100 000)", start);

        start = System.nanoTime();
        for (int i = 0; i < 10_000; i++) list.add(0, i);         // вставка в начало
        print("вставка в начало (10 000)", start);

        start = System.nanoTime();
        for (int i = 0; i < 1_000; i++) list.add(list.size() / 2, i);  // вставка в середину
        print("вставка в середину (1 000)", start);

        start = System.nanoTime();
        for (int i = 0; i < 10_000; i++) list.remove(0);         // удаление из начала
        print("удаление из начала (10 000)", start);

        start = System.nanoTime();
        for (int i = 0; i < 1_000; i++) list.get(list.size() / 2);     // доступ по номеру
        print("получение по индексу (1 000)", start);

        start = System.nanoTime();
        for (int i = 0; i < 100; i++) list.contains(N - 1);      // поиск по образцу
        print("поиск по образцу (100)", start);
        System.out.println();
    }

    // Разница между «сейчас» и start в наносекундах, переводим в миллисекунды.
    static void print(String operation, long start) {
        long ms = (System.nanoTime() - start) / 1_000_000;
        System.out.println("  " + operation + ": " + ms + " мс");
    }

    public static void main(String[] args) {
        test("ArrayList", new ArrayList<>());
        test("LinkedList", new LinkedList<>());
    }
}
