public class RecordTask02 {
    record Student(String name, int age) {}

    public static void main(String[] args) {
        Student s1 = new Student("Аня", 20);
        Student s2 = new Student("Аня", 20);
        Student s3 = new Student("Иван", 22);
        System.out.println("s1.equals(s2): " + s1.equals(s2));
        System.out.println("s1.equals(s3): " + s1.equals(s3));
    }
}
