import java.util.ArrayList;
public class LibraryCard {
    private int borrowingLimit;
    private int booksBorrowed;
    private String cardReference;

    public LibraryCard(int borrowingLimit, int cardNumber) {
        this.borrowingLimit = borrowingLimit;
        this.booksBorrowed = 0;
        this.cardReference = "cardID " + cardNumber;
    }

    public void swipe() {
        booksBorrowed++;
    }

    public boolean expired() {
        return booksBorrowed >= borrowingLimit;
    }

    public String getCardRef() {
        return cardReference;
    }
    
        public String getDescription() {
        return "Library card description"; 
    }
}




