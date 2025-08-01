public abstract class BankAccount {
    private String accountNumber;
    private double accountBalance;
    private User user;
    public BankAccount(String accountNumber, double accountBalance, User user) {
        this.accountNumber = accountNumber;
        this.accountBalance = accountBalance;
        this.user = user;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    public double getAccountBalance() {
        return accountBalance;
    }
    public void setAccountBalance(double accountBalance) {
        this.accountBalance = accountBalance;
    }
    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }
    @Override
    public String toString() {
        return "BankAccount: " +
                "accountNumber= " + accountNumber +
                ", accountBalance= " + accountBalance;
    }
}