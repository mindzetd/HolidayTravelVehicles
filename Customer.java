public class Customer {
    private String customerID;
    private String name;
    private String address;
    private String phonenumber;

    public Customer(String customerID, String name, String address, String phone) {
        this.customerID = customerID;
        this.name = name;
        this.address = address;
        this.phonenumber = phone;
    }
    public String getCustomerID() { 
        return customerID; 
    }
    public String getName() { 
        return name;
     }
    public String getAddress() { 
        return address;
     }
    public String getPhone() { 
        return phonenumber;
     }
    public String toString() {
        return "Customer [ID=" + customerID + ", Name=" + name +
               ", Address=" + address + ", Phone=" + phonenumber + "]";
    }

}
