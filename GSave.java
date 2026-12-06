public class GSave implements BankAccountDecorator {
    private BankAccount bankaccount;

    public GSave(BankAccount bankaccount) {
        setBankAccount(bankaccount);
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
        return "GSave";
    }

    @Override 
    public double getInterestRate() {
        return 0.025;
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
        return bankaccount.showBenefits() + ", Gcash Transfer";
    }
}