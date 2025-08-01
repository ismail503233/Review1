import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        User user1 = new User("farhad", "ahmed", "farhadahmed@gmail.com");
        User user2 = new User("Ismail", "Madey", "Madey500#gmail.com");
        SavingsAccount savings = new SavingsAccount("Savings", 6000000.00, user1, 0.00);
        CheckingAccount checking = new CheckingAccount("Checkings", 120.00, user2);
        ArrayList<BankAccount> accounts = new ArrayList<>();
        accounts.add(savings);
        accounts.add(checking);
        System.out.println(savings);
        System.out.println(checking);
        savings.withdraw(600.00);
        savings.withdraw(500.50);
        savings.calculateInterest();
        checking.withdraw(100);
        System.out.println(savings);
        System.out.println(checking);
    }
}

