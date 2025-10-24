// 7. Bank and Account example
import java.util.*;

class Account {
    String owner;
    double balance;
    public Account(String owner, double balance) {
        this.owner = owner; this.balance = balance;
    }
}
class Bank {
    private List<Account> accounts = new ArrayList<>();
    public void addAccount(Account acc) { accounts.add(acc); }
    public void removeAccount(Account acc) { accounts.remove(acc); }
    public void deposit(Account acc, double amt) { acc.balance += amt; }
    public void withdraw(Account acc, double amt) { acc.balance -= amt; }
}
public class BankMain {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Account acc = new Account("Alice", 1000);
        bank.addAccount(acc);
        bank.deposit(acc, 200);
        bank.withdraw(acc, 100);
        bank.removeAccount(acc);
    }
}
