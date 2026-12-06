public class SavingsAccount implements BankAccount{
    private int accountNumber;
    private String accountName;
    private double balance;

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    @Override 
    public String showInfo() {
        return "Account Number: " + accountNumber + "\nAccount Name: " + accountName + "\nBalance: " + balance;
    }

    @Override
    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String showAccountType() {
        return "Savings Account";
    }

    @Override 
    public double getInterestRate() {
        return 0.01;
    }

    @Override 
    public double computeBalanceWithInterest() {
        return balance + (balance * getInterestRate());
    }

    @Override 
    public String showBenefits() {
        return "Standard Savings Account";
    }
}