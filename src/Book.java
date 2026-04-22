import java.nio.channels.ScatteringByteChannel;

public class Book extends LibraryItem{

    private String author;


    public Book(String title, int UUID, int publicationYear, int numberOFPages, String author) {
        super(title, UUID, publicationYear, numberOFPages);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    //try(){}


    @Override
    public String toString() {
        return "LibraryItem{" +
                "title='" + getTitle() + '\'' +
                ", UUID=" + getUUID() +
                ", publicationYear=" + getPublicationYear() +
                ", numberOFPages=" + getNumberOFPages() +
                "Book{" +
                "author='" + author + '\'' +
                '}';
    }

}
