import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount("A001", "Аня", 1000.0);
        BankAccount a2 = new BankAccount("A002", "Иван", 500.0, AccountType.SAVINGS);
        BankAccount a3 = new BankAccount("A003", "Оля", 200.0, AccountType.CREDIT);

        a1.deposit(500);
        a1.withdraw(200);
        a1.transfer(a2, 300);

        System.out.println(a1);
        System.out.println(a2);
        System.out.println(a3);

        System.out.println("\nПроверка ошибок:");
        a2.withdraw(5000);
        a1.deposit(-100);

        Set<BankAccount> set = new HashSet<>();
        set.add(a1);
        set.add(a2);
        set.add(a3);
        set.add(new BankAccount("A001", "Дубликат", 9999.0));
        System.out.println("Размер HashSet (должно быть 3): " + set.size());
    }
}
