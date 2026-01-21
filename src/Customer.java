public class Customer {
    private int id;
    private String fullName;
    private static int counter = 1;

    Customer (String fullName) {
        this.id = counter++;
        this.fullName = fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getId() {
        return this.id;
    }

    public String getFullName() {
        return this.fullName;
    }
}
