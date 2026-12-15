import java.util.Locale;
import java.util.Objects;

public class BankAccount {
    private String accountNumber;
    private String owner;
    private double balance;
    private AccountType type;

    public BankAccount(String accountNumber, String owner, double balance, AccountType type) {
        this.accountNumber = accountNumber;
        setOwner(owner);
        this.balance = balance;
        this.type = type != null ? type : AccountType.CHECKING;
    }

    public BankAccount(String accountNumber, String owner, double balance) {
        this(accountNumber, owner, balance, AccountType.CHECKING);
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwner() { return owner; }
    public double getBalance() { return balance; }
    public AccountType getType() { return type; }

    public void setOwner(String owner) {
        if (owner == null || owner.isBlank()) {
            System.out.println("Ошибка: имя владельца не может быть пустым.");
            return;
        }
        this.owner = owner;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Ошибка: сумма пополнения должна быть > 0.");
            return;
        }
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Ошибка: сумма снятия должна быть > 0.");
            return false;
        }
        if (type != AccountType.CREDIT && amount > balance) {
            System.out.println("Ошибка: Недостаточно средств.");
            return false;
        }
        balance -= amount;
        return true;
    }

    public void transfer(BankAccount target, double amount) {
        if (target == null || target == this) {
            System.out.println("Ошибка: некорректный целевой счёт.");
            return;
        }
        if (withdraw(amount)) {
            target.deposit(amount);
        }
    }

    public boolean isPositive() {
        return balance >= 0;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Счёт %s (%s, %s): %.2f", accountNumber, owner, type, balance);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BankAccount that)) return false;
        return Objects.equals(accountNumber, that.accountNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountNumber);
    }
}
