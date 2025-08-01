public class CheckingAccount extends BankAccount {
    public CheckingAccount(String accountNumber, double accountBalance, User user) {
        super(accountNumber, accountBalance, user);
    }
    public void withdraw(double withdrawAmount) {
        setAccountBalance(getAccountBalance() - withdrawAmount);
        System.out.println("Your withdrawal was successful.");
    }
}