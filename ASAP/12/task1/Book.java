import java.time.Year;

public class Book {
    private String title;
    private String author;
    private int year;
    private int pages;

    public Book(String title, String author, int year, int pages) {
        setTitle(title);
        setAuthor(author);
        setYear(year);
        this.pages = Math.max(0, pages);
    }

    public Book(String title, String author) {
        this(title, author, Year.now().getValue(), 0);
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public int getPages() { return pages; }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            System.out.println("Ошибка: название книги не может быть пустым.");
            return;
        }
        this.title = title;
    }

    public void setAuthor(String author) {
        if (author == null || author.isBlank()) {
            System.out.println("Ошибка: автор не может быть пустым.");
            return;
        }
        this.author = author;
    }

    public void setYear(int year) {
        int current = Year.now().getValue();
        if (year < 1000 || year > current) {
            System.out.println("Ошибка: год должен быть от 1000 до " + current);
            return;
        }
        this.year = year;
    }

    public boolean isModern() { return year > 2000; }
    public boolean isShort() { return pages < 200; }

    @Override
    public String toString() {
        return title + " — " + author + " (" + year + "), " + pages + " стр.";
    }
}
