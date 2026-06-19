package homework_1;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Random;

public class BankAccount {
    private String ownerName;
    private int balance;
    private LocalDateTime openingDate;
    private boolean isBlocked;
    private String number;

    public BankAccount(String ownerName) {
        this.ownerName = ownerName;
        this.balance = 0;
        this.openingDate = LocalDateTime.now();
        this.isBlocked = false;
        this.number = generateAccountNumber();
    }

    private String generateAccountNumber() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    public boolean deposit(int amount) {
        if (isBlocked || amount <= 0) {
            return false;
        }
        this.balance += amount;
        return true;
    }

    public boolean withdraw(int amount) {
        if (isBlocked || amount <= 0 || amount > this.balance) {
            return false;
        }
        this.balance -= amount;
        return true;
    }

    public boolean transfer(BankAccount otherAccount, int amount) {
        if (otherAccount == null || isBlocked || otherAccount.isBlocked) {
            return false;
        }

        if (this.withdraw(amount)) {
            if (otherAccount.deposit(amount)) {
                return true;
            } else {
                this.balance += amount;
                return false;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "Счет : " + number + " [" +
                "Владелец: " + ownerName +
                ", Баланс: " + balance +
                ", Дата открытия: " + openingDate +
                ", Заблокирован: " + (isBlocked ? "Да" : "Нет") +
                "]";
    }

    // Доп. задание 3: Переопределение equals и hashCode
    @Override
    public boolean equals(Object real) {
        if (this == real) return true;
        if (real == null || getClass() != real.getClass()) return false;
        BankAccount that = (BankAccount) real;
        return Objects.equals(number, that.number); // Счета равны, если равны их номера
    }

    @Override
    public int hashCode() {
        return Objects.hash(number);
    }

    public void setBlocked(boolean blocked) {
        isBlocked = blocked;
    }

    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("Даниил Кровяков");
        BankAccount account2 = new BankAccount("Елена Сергеевна");

        System.out.println("Созданы счета:");
        System.out.println(account1);
        System.out.println(account2);

        System.out.println("\nПополнение счета");
        account1.deposit(1000);
        System.out.println(account1);

        System.out.println("Снятие: " + account1.withdraw(400));
        System.out.println(account1.balance);

        System.out.println("\nПеревод");
        boolean transferResult = account1.transfer(account2, 500);
        System.out.println("Результат: " + transferResult);
        System.out.println("Даниил: " + account1);
        System.out.println("Елена: " + account2);

        System.out.println("\nПопытка перевести");
        System.out.println("Результат: " + account1.transfer(account2, 200));

        account2.setBlocked(true);
        System.out.println("\nСчет заблокирован. Попытка перевода");
        System.out.println("Результат: " + account1.transfer(account2, 50));
    }
}