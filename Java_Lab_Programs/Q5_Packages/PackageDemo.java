import java.util.Scanner;
import transaction.Account;
import reports.Report;
class PackageDemo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Account a=new Account(101,5000);
        System.out.println("1. Deposit  2. Withdraw");
        int choice=sc.nextInt();
        System.out.print("Enter amount: "); double amount=sc.nextDouble();
        if(choice==1)a.deposit(amount);
        else if(choice==2)a.withdraw(amount);
        else System.out.println("Invalid choice");
        new Report().generateReport(a);
        sc.close();
    }
}
