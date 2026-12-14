import java.util.Scanner;
class Student {
    String usn, name;
    void accept(Scanner sc) {
        System.out.print("Enter USN: "); usn = sc.nextLine();
        System.out.print("Enter Name: "); name = sc.nextLine();
    }
    void display() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
    }
}
class StudentProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s1 = new Student(), s2 = new Student();
        System.out.println("Student 1:"); s1.accept(sc);
        System.out.println("Student 2:"); s2.accept(sc);
        System.out.println("\nStudent Details:");
        s1.display(); s2.display();
        sc.close();
    }
}
