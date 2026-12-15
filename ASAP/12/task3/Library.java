import java.time.Year;
import java.util.*;

public class Library {
    private final String name;
    private final Book[] books = new Book[20];
    private int count = 0;
    private final int foundedYear;

    public Library(String name, int foundedYear) {
        this.name = name;
        this.foundedYear = foundedYear;
    }

    public Library(String name) {
        this(name, Year.now().getValue());
    }

    public void addBook(Book b) {
        if (b == null) {
            System.out.println("Ошибка: книга равна null.");
            return;
        }
        if (count >= books.length) {
            System.out.println("Ошибка: нет свободного места.");
            return;
        }
        for (int i = 0; i < count; i++) {
            if (books[i].equals(b)) {
                System.out.println("Ошибка: Дубликат (" + b.getTitle() + ").");
                return;
            }
        }
        books[count++] = b;
    }

    public boolean removeBook(String title) {
        for (int i = 0; i < count; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {
                for (int j = i; j < count - 1; j++) {
                    books[j] = books[j + 1];
                }
                books[--count] = null;
                return true;
            }
        }
        return false;
    }

    public Book[] findByAuthor(String author) {
        List<Book> found = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            if (books[i].getAuthor().equalsIgnoreCase(author)) {
                found.add(books[i]);
            }
        }
        return found.toArray(new Book[0]);
    }

    public Map<Integer, List<Book>> groupByYear() {
        Map<Integer, List<Book>> map = new TreeMap<>();
        for (int i = 0; i < count; i++) {
            map.computeIfAbsent(books[i].getYear(), k -> new ArrayList<>()).add(books[i]);
        }
        return map;
    }

    public Book oldestBook() {
        if (count == 0) return null;
        Book oldest = books[0];
        for (int i = 1; i < count; i++) {
            if (books[i].getYear() < oldest.getYear()) oldest = books[i];
        }
        return oldest;
    }

    public double averageAge() {
        if (count == 0) return 0;
        int current = Year.now().getValue();
        double sum = 0;
        for (int i = 0; i < count; i++) sum += (current - books[i].getYear());
        return sum / count;
    }

    public Set<String> allAuthors() {
        Set<String> authors = new LinkedHashSet<>();
        for (int i = 0; i < count; i++) authors.add(books[i].getAuthor());
        return authors;
    }

    @Override
    public String toString() {
        return "Библиотека «" + name + "» (осн. " + foundedYear + "), книг: " + count;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Library that)) return false;
        return foundedYear == that.foundedYear && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, foundedYear);
    }
}
