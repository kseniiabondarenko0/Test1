import java.util.ArrayList;
import java.util.List;

public abstract class Library {

    private int index;

    public List<String> members = new ArrayList<>();
    public List<String> loans  = new ArrayList<String>();
    public List<String> libraryItems= new ArrayList<String>();
    public List<Integer> daysOfTheLoan= new ArrayList<Integer>();




    public Library() {

        this.index = index;
    }

    public int getIndex() {
        return index;
    }

    public void newItem(String item){
        libraryItems.add(item);
    }

    public void newLoan(String loan){
        loans.add(loan);
    }

    public void newMember(String member){
        members.add(member);
    }

    public void returnItem(String item){
        if(libraryItems.contains(item) == true){
            System.out.println(item);}
        else{
            System.out.println("No matches found");
        }

    }

    public  void printStats(){
    for (int i = 0; i<= libraryItems.size(); i++) {
        System.out.println("Item title: " + libraryItems.get(i) + ", member name" + members.get(i) +
                ", loan date" + loans.get(i) + ", number of days: " + daysOfTheLoan.get(i));
    }



    }


    public abstract void print();
}
