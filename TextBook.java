import java.util.ArrayList;
public class TextBook {
    private String title;
    private int totalChapters;
    private int chaptersRead;

    public TextBook(String title, int totalChapters) {
        this.title = title;
        this.totalChapters = totalChapters;
        this.chaptersRead = 0;
    }

    public String getTitle() {
        return title;
    }

    public void readNextChapter() {
        if (chaptersRead < totalChapters) {
            chaptersRead++;
        } else {
            System.out.println("You've already finished reading the book.");
        }
    }

    public boolean isFinished() {
        return chaptersRead == totalChapters;
    }

    public void closeBook() {
        chaptersRead = 0;
    }

    public void describe() {
        System.out.println(title + " with " + (totalChapters - chaptersRead) + " chapters left to read");
    }
    
    public String getDescription(){
        return "Text book description";
    }
}

