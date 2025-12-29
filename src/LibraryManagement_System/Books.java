package LibraryManagement_System;

public class Books {

	    int bookId;
	    String title;
	    boolean isIssued;

	    public Books(int bookId, String title) {
	        this.bookId = bookId;
	        this.title = title;
	        this.isIssued = false;
	    }

	    public void displayBook() {
	        System.out.println(bookId + " - " + title + " | Issued: " + isIssued);
	    }
	

}
