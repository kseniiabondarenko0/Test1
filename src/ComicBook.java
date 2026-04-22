public class ComicBook extends LibraryItem{

    private String ilustrator;
    public ComicBook(String title, int UUID, int publicationYear, int numberOFPages, String ilustrator) {
        super(title, UUID, publicationYear, numberOFPages);
        this.ilustrator = ilustrator;
    }

    public String getIlustrator() {
        return "\nIllustrated by: "+ ilustrator;
    }

    public void ilustratorCore(String ilustrator){
        System.out.println("Illustrated by: "+ getIlustrator());
    }

    @Override
    public String toString() {
        return "LibraryItem{" +
                "title='" + getTitle() + '\'' +
                ", UUID=" + getUUID() +
                ", publicationYear=" + getPublicationYear() +
                ", numberOFPages=" + getNumberOFPages() +'\'' +
                getIlustrator();
    }

}
