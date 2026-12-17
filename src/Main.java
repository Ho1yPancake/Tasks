import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Point p0 = new Point();
        System.out.println(p0);

        Point a = new Point(0, 0);
        Point b = new Point(3, 4);

        System.out.println(a.distanceTo(b));

        System.out.println(b);

        Point c = new Point(3, 4);
        System.out.println(b.equals(c));
        System.out.println(b.equals(a));
        System.out.println(b.equals(null));
        System.out.println(b.equals("3,4"));

        System.out.println(Point.getCount());

        /*---------------------------------------------------*/

        BankAccount acc1 = new BankAccount("408178100001", "Алексей", 1000);
        BankAccount acc2 = new BankAccount("408178100002", "Дмитрий", 500);

        try {
            acc1.deposit(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            acc1.withdraw(2000);
        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("Баланс до перевода: " + acc1.getBalance() + " и " + acc2.getBalance());
        try {
            acc1.transfer(acc2, 1500);
        } catch (InsufficientFundsException e) {
            System.out.println("Не удалось перевести: " + e.getMessage());
        }
        System.out.println("Баланс после неудачного перевода: " + acc1.getBalance() + " и " + acc2.getBalance());

        try {
            acc1.transfer(acc2, 300);
            System.out.println("Перевод прошёл. Новые балансы: " + acc1.getBalance() + " и " + acc2.getBalance());
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
    }
}