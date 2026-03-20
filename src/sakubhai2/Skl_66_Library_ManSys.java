package sakubhai2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Scanner;
// Library Management system
class MyBook{
    String bname;
    String bauthor;
    String bissuedto;
    String date;       // Issued on
    public MyBook(String bname,String bauthor){
        this.bname=bname;
        this.bauthor=bauthor;
        this.bissuedto=null;
        this.date=null;
    }
    public boolean isIssued(){
        return bissuedto!=null;
    }
    public void returnBook(){
        this.bissuedto=null;
        this.date=null;
    }
    public void issue(String bissuedto,String date){
        this.bissuedto=bissuedto;
        this.date=date;
    }
    public String toString(){
        return "Book name:"+bname+"\nBook Author:"+bauthor+"\nIssued to:"+bissuedto+"\nIssued on:"+date;
    }
}
class Library {
    Collection<MyBook> books = new ArrayList<>();
    public void addBook(String bname, String bauthor) {
        books.add(new MyBook(bname, bauthor));
        System.out.println("Book added successfully!");
    }

    public void issueBook(String bookName, String user, String date) {
        for (MyBook book : books) {
            // This we have used to check whether the book is available and not being issued by someone
            if (book.bname.equalsIgnoreCase(bookName) && !book.isIssued()) {
                book.issue(user, date);
                System.out.println("Book issued successfully!");
                return;
            }
        }
        System.out.println("Book not available or already issued.");
    }

    public void returnBook(String bookName) {
        for (MyBook book : books) {
            // This we have used to check whether the book is available or being issued by someone
            if (book.bname.equalsIgnoreCase(bookName) && book.isIssued()) {
                book.returnBook();
                System.out.println("Book returned successfully!");
                return;
            }
        }
        System.out.println("This book is not issued or doesn't exist.");
    }

    public void showBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        for (MyBook book : books) {
            System.out.println(book);
        }
    }
}
public class Skl_66_Library_ManSys {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        boolean flag = true;
        while (flag) {
            System.out.println("\n1. Add Book\n2. Issue Book\n3. Return Book\n4. Show Books\n5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter book name: ");
                    String bname = sc.next();
                    System.out.print("Enter author name: ");
                    String bauthor = sc.next();
                    library.addBook(bname, bauthor);
                    break;
                case 2:
                    System.out.print("Enter book name to issue: ");
                    String bookName = sc.next();
                    System.out.print("Enter your name: ");
                    String user = sc.next();
                    System.out.print("Enter issue date (dd/mm/yy): ");
                    String date = sc.next();
                    library.issueBook(bookName, user, date);
                    break;
                case 3:
                    System.out.print("Enter book name to return: ");
                    String returnBookName = sc.next();
                    library.returnBook(returnBookName);
                    break;
                case 4:
                    library.showBooks();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    flag = false;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}