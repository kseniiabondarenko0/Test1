public class Loan extends Library{

    public double date;

    public int daysForTheLoan;

    public Loan(double date, int daysForTheLoan) {
        super();
        this.date = date;
        this.daysForTheLoan = daysForTheLoan;
    }


    public double getDate() {
        return date;
    }

    public int getDaysForTheLoan() {
        return daysForTheLoan;
    }

    @Override
    public void print(){
        System.out.println("Member " + members.get(getIndex()) +
                "borrowed" + libraryItems.get(getIndex())+ " for " + daysOfTheLoan.get(getIndex())+ " days.");
    }



    }
