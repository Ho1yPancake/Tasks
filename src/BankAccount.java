public class BankAccount {
    private String number;
    private final String owner;
    private double balance;

    public BankAccount(String number, String owner, double balance) {
        this.number = number;
        this.owner = owner;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public String getNumber() {
        return number;
    }

    public String getOwner() {
        return owner;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Нельзя положить отрицательную сумму или 0");
        }
        this.balance += amount;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма снятия должна быть больше 0");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Не хватает денег на счёте");
        }
        this.balance -= amount;
    }

    public void transfer(BankAccount to, double amount) throws InsufficientFundsException {
        this.withdraw(amount);
        to.deposit(amount);
    }
}