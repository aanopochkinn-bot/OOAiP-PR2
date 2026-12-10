import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

// Задание 4: пользователь вводит год, месяц, число, часы и минуты,
// а программа создаёт из них объекты Calendar и Date.
public class Zadanie4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Год: ");
        int year = scanner.nextInt();
        System.out.print("Месяц (1-12): ");
        int month = scanner.nextInt();
        System.out.print("Число: ");
        int day = scanner.nextInt();
        System.out.print("Часы: ");
        int hours = scanner.nextInt();
        System.out.print("Минуты: ");
        int minutes = scanner.nextInt();

        // Calendar: собираем дату по частям.
        // В Calendar месяцы считаются с НУЛЯ (январь = 0), поэтому month - 1.
        Calendar calendar = Calendar.getInstance();
        calendar.set(year, month - 1, day, hours, minutes, 0);

        // Date: получаем из календаря готовую дату.
        Date date = calendar.getTime();

        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy HH:mm");
        System.out.println("Calendar: " + format.format(calendar.getTime()));
        System.out.println("Date:     " + format.format(date));
        System.out.println("Date (как есть): " + date);
    }
}
