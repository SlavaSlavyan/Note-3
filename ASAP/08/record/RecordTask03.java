import java.util.Scanner;

public class RecordTask03 {
    record Student(String name, int age) {}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[3];
        for (int i = 0; i < 3; i++) {
            System.out.print("Имя студента " + (i + 1) + ": ");
            String name = sc.nextLine().trim();
            int age;
            while (true) {
                System.out.print("Возраст (от 17 до 69): ");
                age = Integer.parseInt(sc.nextLine().trim());
                if (age > 16 && age < 70) break;
                System.out.println("Ошибка: возраст должен быть больше 16 и меньше 70!");
            }
            students[i] = new Student(name, age);
        }
        System.out.println("\nСписок студентов:");
        for (Student s : students) System.out.println(s);
        System.out.println("s1.equals(s2): " + students[0].equals(students[1]));
        System.out.println("s1.equals(s3): " + students[0].equals(students[2]));
    }
}
