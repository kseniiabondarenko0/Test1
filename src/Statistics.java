public class Statistics extends Library{

    public Statistics() {
        super();
    }

    @Override
    public void print() {
        libraryItems.stream().sorted().forEach(System.out::println);
    }



}
