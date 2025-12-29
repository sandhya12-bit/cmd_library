package LibraryManagement_System;

public class Student {
    int studentId;
    String name;

    public Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public void issueBook(Books book) {
        if (!book.isIssued) {
            book.isIssued = true;
            System.out.println(name + " issued the book: " + book.title);
        } else {
            System.out.println("Book already issued.");
        }
    }

    public void returnBook(Books book) {
        book.isIssued = false;
        System.out.println(name + " returned the book: " + book.title);
    }
}
