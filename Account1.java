class Account {
    private double balance;

    protected double getBalance() { return balance; }

    protected void deposit(double amt) { balance += amt; }
    protected void withdraw(double amt) { balance -= amt; }
}

class CurrentAccount extends Account {
    private double overdraft = 5000;

    public void withdrawAmount(double amt) {
        if (amt <= getBalance() + overdraft) {
            withdraw(amt);
            System.out.println("Withdraw successful");
        } else {
            System.out.println("Limit exceeded");
        }
    }
}
public class Account1 {
    public static void main(String[] args) {

        CurrentAccount acc = new CurrentAccount();

        acc.deposit(5000);

        acc.withdrawAmount(7000);  // within overdraft
        acc.withdrawAmount(4000);  // may exceed limit

        System.out.println("Remaining Balance: " + acc.getBalance());
    }
}
