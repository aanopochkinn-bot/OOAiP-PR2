import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

// Задание 1: вывести фамилию разработчика, дату и время ПОЛУЧЕНИЯ задания
// и дату и время СДАЧИ задания (сдача = текущий момент, берём через new Date()).
public class Zadanie1 {
    public static void main(String[] args) {
        String developer = "Анопочкин";          // фамилия разработчика

        // Дата получения задания – задаём сами через Calendar.
        // Поменяй на свою: год, месяц (январь = 0!), число, часы, минуты.
        Calendar calendar = Calendar.getInstance();
        calendar.set(2026, Calendar.DECEMBER, 1, 10, 0);
        Date received = calendar.getTime();

        // Дата сдачи – прямо сейчас, в момент запуска программы.
        Date submitted = new Date();

        // Шаблон, как показывать дату: день.месяц.год часы:минуты
        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy HH:mm");

        System.out.println("Разработчик: " + developer);
        System.out.println("Задание получено: " + format.format(received));
        System.out.println("Задание сдано:    " + format.format(submitted));
    }
}
