import java.text.DateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

// Задание 3: класс Student с датой рождения.
// toString() показывает студента, а отдельный метод возвращает дату рождения
// в нужном формате: короткий, средний или полный.
public class Zadanie3 {

    static class Student {
        String name;
        Date birthDate;      // поле для даты рождения

        Student(String name, Date birthDate) {
            this.name = name;
            this.birthDate = birthDate;
        }

        // format – DateFormat.SHORT (короткий), MEDIUM (средний) или FULL (полный)
        String getBirthDate(int format) {
            DateFormat df = DateFormat.getDateInstance(format, Locale.forLanguageTag("ru"));
            return df.format(birthDate);
        }

        // toString() вызывается сам, когда объект печатают через println
        public String toString() {
            return "Студент: " + name + ", дата рождения: " + getBirthDate(DateFormat.MEDIUM);
        }
    }

    public static void main(String[] args) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2005, Calendar.MARCH, 15);              // 15 марта 2005
        Student student = new Student("Иван Петров", calendar.getTime());

        System.out.println(student);                          // здесь сработает toString()
        System.out.println("Короткий формат: " + student.getBirthDate(DateFormat.SHORT));
        System.out.println("Средний формат:  " + student.getBirthDate(DateFormat.MEDIUM));
        System.out.println("Полный формат:   " + student.getBirthDate(DateFormat.FULL));
    }
}
