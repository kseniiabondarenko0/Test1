public class Member implements ISBorrowable {
    private long UUID;
    private String name;
    private int age;
    private boolean status;


    public Member(long UUID, String name, int age, boolean status) {
        this.UUID = UUID;
        this.name = name;
        this.age = age;
        this.status = false;
    }

    public boolean isStatus() {
        return status;
    }

    public boolean changeStatus() {
        return true;
    }


    public long getUUID() {
        return UUID;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean iSBorrowable() {
        if(isStatus() == true){
            System.out.println("The member is active");
            changeStatus();
        } else if (isStatus() == false) {
            System.out.println("The member is not active");
            return false;
        }
        return false;
    }

}
