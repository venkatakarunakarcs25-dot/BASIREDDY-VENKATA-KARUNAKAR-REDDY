import java.util.Scanner;
class Book {
    int bookID; String title, author; double price;
    static int count = 0;
    Book(int id, String t, String a, double p) {
        bookID=id; title=t; author=a; price=p; count++;
    }
    void display() {
        System.out.println("ID: "+bookID+" Title: "+title+
            " Author: "+author+" Price: "+price);
    }
    void search(int id) { if (bookID == id) display(); }
    void search(String t) { if (title.equalsIgnoreCase(t)) display(); }
    Book costlier(Book b) { return price >= b.price ? this : b; }
}
class BookProgram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Book[] books={new Book(101,"Java","James",500),
                      new Book(102,"Python","Guido",700),
                      new Book(103,"C Programming","Dennis",400)};
        for(Book b:books) b.display();
        System.out.print("Enter Book ID: ");
        int id=sc.nextInt(); boolean found=false;
        for(Book b:books) if(b.bookID==id){b.search(id);found=true;break;}
        if(!found) System.out.println("Book not found");
        sc.nextLine();
        System.out.print("Enter Book Title: ");
        String title=sc.nextLine(); found=false;
        for(Book b:books) if(b.title.equalsIgnoreCase(title)){b.search(title);found=true;break;}
        if(!found) System.out.println("Book not found");
        Book costly=books[0];
        for(int i=1;i<books.length;i++) costly=costly.costlier(books[i]);
        System.out.println("Costlier book:"); costly.display();
        System.out.println("Total books created: "+Book.count);
        sc.close();
    }
}
