public class Magazine extends LibraryItem{

    private int issueNumber;

    public Magazine(String title, int UUID, int publicationYear, int numberOFPages, int issueNumber) {
        super(title, UUID, publicationYear, numberOFPages);
        this.issueNumber = issueNumber;
    }

    @Override
    public String toString() {
        return "LibraryItem{" +
                "title='" + getTitle() + '\'' +
                ", UUID=" + getUUID() +
                ", publicationYear=" + getPublicationYear() +
                ", numberOFPages=" + getNumberOFPages() +
                "Book{" +
                "issue number='" + issueNumber + '\'' +
                '}';

    }
}
