package reports;
import transaction.Account;
public class Report {
    public void generateReport(Account a){
        System.out.println("\nACCOUNT REPORT");
        System.out.println("Account Number: "+a.getAccountNumber());
        System.out.println("Balance: "+a.getBalance());
    }
}
