public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("Война и мир", "Л. Толстой", 1869, 1300);
        Book b2 = new Book("Метро 2033", "Д. Глуховский", 2005, 384);
        Book b3 = new Book("Заметки программиста", "Н. Моско");

        Book[] books = {b1, b2, b3};
        for (Book b : books) {
            System.out.println(b + " | современная: " + b.isModern() + " | короткая: " + b.isShort());
        }

        System.out.println("\nПопытка задать пустое название:");
        b1.setTitle("   ");
        System.out.println("После попытки: " + b1);
    }
}
