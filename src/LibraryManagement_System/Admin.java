package LibraryManagement_System;

public class Admin {
    public static void main(String[] args) {

        Books book1 = new Books(101, "Java Programming");
        Student student1 = new Student(1, "Sandhya");

        book1.displayBook();
        student1.issueBook(book1);
        book1.displayBook();
        student1.returnBook(book1);
        book1.displayBook();
    }
}
