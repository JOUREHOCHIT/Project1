import java.util.ArrayList;
public class Library {
    private TextBook[] bookShelf;
    private int nextBook;
    private int borrowers;

    public Library(int maxBooks) {
        bookShelf = new TextBook[maxBooks];
        for (int i = 0; i < maxBooks; i++) {
            bookShelf[i] = new TextBook("Text Book " + (i + 1), 10); 
        }
        nextBook = 0;
        borrowers = 0;
        bookShelf[nextBook] = new TextBook("Computer Science and Artificial Intelligence", 10);
        nextBook++;
        bookShelf[nextBook] = new TextBook("Computer Science Handbook", 10);
        nextBook++;
        bookShelf[nextBook] = new TextBook("24th Australasian Computer Science Conference (ACSC 2001)", 10);
        nextBook++;
        bookShelf[nextBook] = new TextBook("Computer Science and Law", 10);
        nextBook++;
    }

    public LibraryCard issueCard() {
        return new LibraryCard(5, borrowers++);
    }

    public TextBook borrowBook(LibraryCard card) {
        if (nextBook < bookShelf.length && !card.expired()) {
            TextBook borrowedBook = bookShelf[nextBook];
            bookShelf[nextBook] = null;
            nextBook++;
            card.swipe();
            return borrowedBook;
        } else {
            return null;
        }
    }

    public void returnBook(TextBook book) {
        if (nextBook > 0) {
            nextBook--;
            bookShelf[nextBook] = book;
        }
    }

    public void describe() {
        System.out.println("The library has " + (bookShelf.length - nextBook) + " books left on the shelf and has issued " + borrowers + " library cards");
    }
}




