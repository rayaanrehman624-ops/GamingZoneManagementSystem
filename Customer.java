
public class Customer {

    private int customerId;
    private String name;
    private String phone;
    private int groupSize;

    public Customer(int customerId, String name,
                    String phone, int groupSize) {

        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.groupSize = groupSize;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public int getGroupSize() {
        return groupSize;
    }

    public void displayCustomer() {
        System.out.println(
            "ID: " + customerId +
            " | Name: " + name +
            " | Phone: " + phone +
            " | People: " + groupSize
        );
    }
}
