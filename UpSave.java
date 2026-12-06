public class UpSave implements BankAccountDecorator {
    private BankAccount bankaccount;

    public UpSave(BankAccount bankAccount) {
        setBankAccount(bankAccount);
    }

    @Override 
    public void setBankAccount(BankAccount bankaccount) {
        this.bankaccount = bankaccount;
    }

    @Override 
    public String showInfo() {
        return bankaccount.showInfo();
    }

    @Override 
    public String showAccountType() {
        return "UpSave";
    }

    @Override 
    public double getInterestRate() {
        return 0.04;
    }

    @Override 
    public double getBalance() {
        return bankaccount.getBalance();
    }

    @Override 
    public double computeBalanceWithInterest() {
        return bankaccount.getBalance() + (bankaccount.getBalance() * getInterestRate());
    }

    @Override 
    public String showBenefits() {
        return bankaccount.showBenefits() + ", With Insurance";
    }
}