public class Contact {
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String address;
    private String contactNumber;

    public Contact(String firstName, String lastName, String username, String password, String address, String contactNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.address = address;
        this.contactNumber = contactNumber;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getAddress() { return address; }
    public String getContactNumber() { return contactNumber; }
}