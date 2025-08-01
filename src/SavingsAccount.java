public class SavingsAccount extends BankAccount {
    private double interestRate;
    public SavingsAccount(String accountNumber, double accountBalance, User user, double interestRate) {
        super(accountNumber, accountBalance, user);
        this.interestRate = interestRate;
    }
    public double getInterestRate() {
        return interestRate;
    }
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
    public void calculateInterest(){
        setAccountBalance(getAccountBalance() * .2);
    }

    public void withdraw(double withdrawAmount) {

        if (getAccountBalance() - withdrawAmount >= 100) {
            setAccountBalance(getAccountBalance() - withdrawAmount); // Update the balance
            System.out.println("Your withdrawal was successful.");
        } else {
            System.out.println("Your withdrawal attempt failed. Minimum balance of $100 required.");
        }
    }
}