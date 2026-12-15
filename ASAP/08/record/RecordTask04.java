import java.util.List;
import java.util.Scanner;

public class RecordTask04 {
    record Book(String title, String author, String genre, int year) {
        @Override
        public String toString() {
            return genre + " "" + title + "" (" + year + ") — " + author;
        }
    }

    public static void main(String[] args) {
        List<Book> library = List.of(
            new Book("Война и мир", "Толстой", "Роман-эпопея", 1869),
            new Book("Анна Каренина", "Толстой", "Роман", 1877),
            new Book("Преступление и наказание", "Достоевский", "Роман", 1866),
            new Book("Мастер и Маргарита", "Булгаков", "Фантастика", 1967),
            new Book("Евгений Онегин", "Пушкин", "Роман в стихах", 1833),
            new Book("Отцы и дети", "Тургенев", "Роман", 1862),
            new Book("Мёртвые души", "Гоголь", "Поэма", 1842)
        );

        for (Book b : library) System.out.println(b);

        Scanner sc = new Scanner(System.in);
        System.out.print("\nИскать по (автор / год / жанр): ");
        String mode = sc.nextLine().trim().toLowerCase();
        System.out.print("Введите значение для поиска: ");
        String query = sc.nextLine().trim().toLowerCase();

        boolean found = false;
        for (Book b : library) {
            boolean match = switch (mode) {
                case "автор" -> b.author().toLowerCase().contains(query);
                case "год" -> String.valueOf(b.year()).equals(query);
                case "жанр" -> b.genre().toLowerCase().contains(query);
                default -> false;
            };
            if (match) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) System.out.println("Ничего не найдено.");
    }
}
