import java.util.Random;

public class Student {
    private String name;
    private Library library;
    private LibraryCard libraryCard;
    private TextBook currentTextBook;

    public Student(String name, Library library) {
        this.name = name;
        this.library = library;
        this.libraryCard = library.issueCard();
        this.currentTextBook = null;
    }

    public boolean finishedStudies() {
        return currentTextBook == null && libraryCard.expired();
    }

    public void study() {
        if (currentTextBook == null) {
            borrowTextBook();
        } else if (!currentTextBook.isFinished()) {
            readChapter();
        } else {
            closeAndReturnBook();
        }
    }

    public void describe() {
        System.out.println(getDescription());
    }

    private void borrowTextBook() {
        currentTextBook = library.borrowBook(libraryCard);
    }

    private void readChapter() {
        currentTextBook.readNextChapter();
    }

    private void closeAndReturnBook() {
        library.returnBook(currentTextBook);
        currentTextBook = null;
    }

    private String getDescription() {
      if (currentTextBook == null) {
        return name + " does not have a book and " + libraryCard.getDescription();
      } else {
        return name + " has a book " + currentTextBook.getDescription();
      }
    }
    
    public String getName(){
        return name;
    }
}


