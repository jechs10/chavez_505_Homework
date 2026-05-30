import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== ENUM 1: DayOfWeek ===\n");

        for (DayOfWeek day : DayOfWeek.values()) {
            System.out.println(day);
        }

        System.out.println();
        DayOfWeek today = DayOfWeek.FRIDAY;
        System.out.println("Сегодня: " + today.getRussianName());
        System.out.println("Завтра: " + today.next().getRussianName());
        System.out.println("Вчера: " + today.previous().getRussianName());
        System.out.println("Дней до воскресенья: " + today.daysUntil(DayOfWeek.SUNDAY));
        System.out.println("Это выходной? " + today.isWeekend());

        System.out.println("\nРабочие дни:");
        for (DayOfWeek day : DayOfWeek.values()) {
            if (day.isWorkday()) System.out.println("  " + day.getRussianName());
        }

        DayOfWeek found = DayOfWeek.fromRussianName("Среда");
        System.out.println("\nНайден по имени: " + found);

        System.out.println("\n=== ENUM 2: Planet ===\n");

        double earthWeight = 75.0;
        double mass = earthWeight / Planet.EARTH.surfaceGravity();

        System.out.printf("Вес на Земле: %.2f кг%n", earthWeight);
        System.out.println();

        for (Planet p : Planet.values()) {
            System.out.printf("%-10s | вес: %6.2f Н | гравитация: %5.2f м/с²  | %s%n",
                    p.name(),
                    p.surfaceWeight(mass),
                    p.surfaceGravity(),
                    p.isGasGiant() ? "газовый гигант" : "твёрдая планета");
        }

        System.out.println("\nСамая массивная планета: " + Planet.heaviest());

        System.out.println("\nВнутренние планеты:");
        for (Planet p : Planet.values()) {
            if (p.isInnerPlanet()) System.out.println("  " + p);
        }

        System.out.println("\n=== КЛАСС Book: toString / equals / hashCode / clone / compareTo ===\n");

        Book b1 = new Book("Мастер и Маргарита", "Булгаков", 1967, 450.0, 480);
        Book b2 = new Book("Мастер и Маргарита", "Булгаков", 1967, 450.0, 480);
        Book b3 = new Book("Белая гвардия",       "Булгаков", 1925, 380.0, 320);
        Book b4 = new Book("Война и мир",          "Толстой",  1869, 700.0, 1300);
        Book b5 = new Book("Анна Каренина",        "Толстой",  1878, 520.0, 860);

        System.out.println("b1.toString(): " + b1);
        System.out.println("b2.toString(): " + b2);
        System.out.println();

        System.out.println("b1.equals(b2): " + b1.equals(b2));
        System.out.println("b1.equals(b3): " + b1.equals(b3));
        System.out.println("b1 == b2 (ссылки): " + (b1 == b2));
        System.out.println();

        System.out.println("b1.hashCode(): " + b1.hashCode());
        System.out.println("b2.hashCode(): " + b2.hashCode());
        System.out.println("Хэш-коды равны: " + (b1.hashCode() == b2.hashCode()));
        System.out.println();

        Book b1Clone = b1.clone();
        b1Clone.setPrice(999.0);
        System.out.println("Оригинал после клонирования: " + b1);
        System.out.println("Клон с изменённой ценой:     " + b1Clone);
        System.out.println();

        List<Book> books = new ArrayList<>(Arrays.asList(b1, b2, b3, b4, b5));
        Collections.sort(books);
        System.out.println("Книги после сортировки (по автору, затем по названию):");
        for (Book b : books) {
            System.out.println("  " + b.getAuthor() + " — " + b.getTitle());
        }

        System.out.println("\n=== КЛАСС Library: toString / equals / hashCode / clone ===\n");

        Library lib1 = new Library("Городская библиотека", "ул. Ленина, 5");
        lib1.addBook(b1);
        lib1.addBook(b3);
        lib1.addBook(b4);
        lib1.addBook(b5);

        Library lib2 = new Library("Городская библиотека", "ул. Ленина, 5");
        lib2.addBook(b2);

        System.out.println("lib1: " + lib1);
        System.out.println("lib2: " + lib2);
        System.out.println();

        System.out.println("lib1.equals(lib2): " + lib1.equals(lib2));
        System.out.println("lib1.hashCode() == lib2.hashCode(): " + (lib1.hashCode() == lib2.hashCode()));
        System.out.println();

        System.out.println("Книги в библиотеке:");
        for (Book b : lib1.getBooks()) {
            System.out.println("  " + b.getTitle() + " — " + b.getAuthor());
        }

        System.out.println("\nПоиск по автору 'Толстой':");
        for (Book b : lib1.findByAuthor("Толстой")) {
            System.out.println("  " + b.getTitle());
        }

        System.out.printf("%nОбщая стоимость фонда: %.2f руб.%n", lib1.totalValue());

        Library libClone = lib1.clone();
        libClone.addBook(new Book("Преступление и наказание", "Достоевский", 1866, 410.0, 520));
        System.out.println("\nОригинал после клонирования: " + lib1);
        System.out.println("Клон с добавленной книгой:   " + libClone);
    }
}
