import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library("Городская библиотека №1", 1990);
        lib.addBook(new Book("Война и мир", "Толстой", 1869, 1300));
        lib.addBook(new Book("Анна Каренина", "Толстой", 1877, 864));
        lib.addBook(new Book("Преступление и наказание", "Достоевский", 1866, 672));
        lib.addBook(new Book("Мастер и Маргарита", "Булгаков", 1967, 480));
        lib.addBook(new Book("Метро 2033", "Глуховский", 2005, 384));

        System.out.println(lib);
        lib.addBook(new Book("Война и мир", "Толстой", 1869, 1300));

        System.out.println("\nКниги Толстого: " + Arrays.toString(lib.findByAuthor("Толстой")));
        System.out.println("Группировка по годам: " + lib.groupByYear());
        System.out.println("Самая старая книга: " + lib.oldestBook());
        System.out.printf("Средний возраст книг: %.1f лет%n", lib.averageAge());

        lib.removeBook("Метро 2033");
        System.out.println("После удаления: " + lib);
        System.out.println("Все авторы: " + lib.allAuthors());
    }
}
