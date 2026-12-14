import java.util.Scanner;
class EmailStringProgram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter email: ");
        String email=sc.nextLine().trim();
        System.out.println("Trimmed email: "+email);
        int at=email.indexOf('@');
        if(at<=0 || at!=email.lastIndexOf('@') || at==email.length()-1){
            System.out.println("Invalid email address");sc.close();return;
        }
        System.out.println("Length: "+email.length());
        System.out.println("Username: "+email.substring(0,at));
        String domain=email.substring(at+1);
        System.out.println("Domain: "+domain);
        System.out.println(domain.equalsIgnoreCase("bmsce.ac.in")?
            "Belongs to BMSCE":"Does not belong to BMSCE");
        System.out.println("Lowercase: "+email.toLowerCase());
        System.out.print("Enter prefix: "); String prefix=sc.nextLine();
        System.out.println(email.startsWith(prefix)?"Prefix matched":"Prefix not matched");
        System.out.println(email.toLowerCase().endsWith("bmsce.ac.in")?
            "Ends with valid domain":"Does not end with valid domain");
        if(domain.equalsIgnoreCase("bmsce.ac.in"))
            System.out.println("Updated email: "+email.substring(0,at+1)+"cse.bmsce.ac.in");
        else System.out.println("Domain not replaced");
        System.out.print("Enter sequence to search: "); String seq=sc.nextLine();
        System.out.println(email.contains(seq)?"Sequence found":"Sequence not found");
        System.out.print("Enter another email: "); String second=sc.nextLine().trim();
        System.out.println(email.equalsIgnoreCase(second)?
            "Emails are identical":"Emails are different");
        sc.close();
    }
}
