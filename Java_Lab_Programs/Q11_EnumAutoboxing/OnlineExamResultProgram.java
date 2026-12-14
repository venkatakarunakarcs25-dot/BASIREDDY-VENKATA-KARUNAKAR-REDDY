import java.util.Scanner;
enum Result { PASS, FAIL, ABSENT }
class Student {
    String usn,name;
    Integer marks;
    Result resultStatus;
    void accept(Scanner sc) {
        System.out.print("Enter USN: ");usn=sc.nextLine();
        System.out.print("Enter Name: ");name=sc.nextLine();
        System.out.print("Enter Marks (-1 if absent): ");int m=sc.nextInt();
        marks=m; // Autoboxing: int to Integer
        int value=marks; // Unboxing: Integer to int
        if(value==-1)resultStatus=Result.ABSENT;
        else if(value>=40)resultStatus=Result.PASS;
        else resultStatus=Result.FAIL;
    }
    void display() {
        System.out.println("\nUSN: "+usn);
        System.out.println("Name: "+name);
        System.out.println("Marks: "+marks);
        System.out.println("Result: "+resultStatus);
    }
}
class OnlineExamResultProgram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Student s=new Student();s.accept(sc);s.display();sc.close();
    }
}
