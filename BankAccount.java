public interface BankAccount {
    String showAccountType();
    double getInterestRate();
    double getBalance();
    double computeBalanceWithInterest();
    String showInfo();
    String showBenefits();
}