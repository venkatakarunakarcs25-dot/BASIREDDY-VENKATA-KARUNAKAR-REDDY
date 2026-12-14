package transaction;
public class Account {
    private int accountNumber; private double balance;
    public Account(int n,double b){accountNumber=n;balance=b;}
    public void deposit(double amount){
        if(amount>0){balance+=amount;System.out.println("Deposit successful");}
        else System.out.println("Invalid amount");
    }
    public void withdraw(double amount){
        if(amount<=0)System.out.println("Invalid amount");
        else if(amount>balance)System.out.println("Insufficient balance");
        else{balance-=amount;System.out.println("Withdrawal successful");}
    }
    public int getAccountNumber(){return accountNumber;}
    public double getBalance(){return balance;}
}
