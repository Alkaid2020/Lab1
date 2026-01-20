/**
 * Represents a Book with a title, author, and page count.
 */
public class Book {
    private String title;
    private String author;
    private int pages;

    /**
     * Creates a new Book object.
     * @param title The title of the book
     * @param author The author of the book
     * @param pages The total number of pages
     */
    public Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    public String getTitle() { return this.title; }
    public String getAuthor() { return this.author; }
    public int getPages() { return this.pages; }
}