// 20. BankAccount and SavingsAccount

class BankAccount {
    protected String accNo, holder;
    protected double balance;
    public BankAccount(String accNo, String holder, double balance) {
        this.accNo = accNo; this.holder = holder; this.balance = balance;
    }
    public void deposit(double amt) { balance += amt; }
    public void withdraw(double amt) { balance -= amt; }
    public double getBalance() { return balance; }
}
class SavingsAccount extends BankAccount {
    private double interestRate;
    public SavingsAccount(String accNo, String holder, double balance, double rate) {
        super(accNo, holder, balance); interestRate = rate;
    }
    public void applyInterest() { balance += balance * interestRate; }
}

public class BankAccountMain {
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount("001", "Alice", 500, 0.05);
        sa.deposit(100);
        sa.applyInterest();
        System.out.println(sa.getBalance());
    }
}
