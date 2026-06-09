package model;

public class Customer {
    private String firstName;
    private String lastName;
    private String email;

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        String s = " First Name: " + firstName +
                "\n Last Name: " + lastName +
                "\n Email: " + email;
        return s;
    }

    public Customer(String firstName, String lastName , String email){
        if (!email.contains("@") || !email.contains(".")){
            throw new IllegalArgumentException("Invalid email format");
        }
        this.firstName =firstName;
        this.lastName=lastName;
        this.email=email;
    }
}
