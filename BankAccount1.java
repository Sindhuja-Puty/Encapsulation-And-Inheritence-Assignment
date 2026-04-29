class BankAccount{
    private int AccountNumber;
    private double Balance;

    public void deposit(double amount){
        Balance += amount;
    }
    public void withdrawl(double amount){
        Balance -= amount;
    }
    public double getBalance(){
        return Balance;
    }
}
class SavingAccount extends BankAccount{
    private double IntrestRate;

    public void setIntrestRate(double rate){
        this.IntrestRate = rate;
    }
     public double calculateIntrest(){
        return getBalance() * IntrestRate / 100;
    }

    
}

public class BankAccount1{
    public static void main(String[] args) {
        SavingAccount s1 = new SavingAccount();

        s1.deposit(100000);
        s1.withdrawl(2000);
        s1.setIntrestRate(5);

        System.out.println("Balance :- " +s1.getBalance());
        System.out.println("Interest :- "+s1.calculateIntrest());
    }
}
