import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

// Задание 2: сравнить дату, которую ввёл пользователь, с текущей датой и временем.
public class Zadanie2 {
    public static void main(String[] args) {
        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy HH:mm");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите дату и время (например 31.12.2026 18:30): ");
        String text = scanner.nextLine();

        try {
            Date userDate = format.parse(text);   // текст -> объект Date
            Date now = new Date();                // текущее системное время

            System.out.println("Сейчас:        " + format.format(now));
            System.out.println("Вы ввели:      " + format.format(userDate));

            if (userDate.before(now)) {
                System.out.println("Введённая дата РАНЬШЕ текущей (уже прошла)");
            } else if (userDate.after(now)) {
                System.out.println("Введённая дата ПОЗЖЕ текущей (ещё не наступила)");
            } else {
                System.out.println("Даты совпадают");
            }
        } catch (ParseException e) {              // ввели не в том формате
            System.out.println("Неверный формат. Нужно так: дд.мм.гггг чч:мм");
        }
    }
}
