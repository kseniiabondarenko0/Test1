public class LibraryItem implements Borrowable{

    private String title;
    private int UUID;
    private int publicationYear;
    private int numberOFPages;
    private boolean bookStatus;


    public LibraryItem(String title, int UUID, int publicationYear, int numberOFPages) {
        this.title = title;
        this.UUID = UUID;
        this.publicationYear = publicationYear;
        this.numberOFPages = numberOFPages;
        this.bookStatus = bookStatus;
    }

    public String getTitle() {
        return title;
    }

    public int getUUID() {
        return UUID;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public int getNumberOFPages() {
        return numberOFPages;
    }

    @Override
    public String toString() {
        return "LibraryItem{" +
                "title='" + getTitle() + '\'' +
                ", UUID=" + getUUID() +
                ", publicationYear=" + getPublicationYear() +
                ", numberOFPages=" + getNumberOFPages() +
                '}';
    }

    @Override
    public void isAvailable(){
        if(bookStatus == false ){
            System.out.println("The book is not available. Current book status: " + bookStatus);
        } else if (bookStatus == true){  System.out.println( "The book is available. Current status: " + bookStatus);
        }
}
}
