package banking.model;

import java.util.ArrayList;     // array list
import java.util.Collections;   // stores multiple array IDs
import java.util.List;

public class Customer {

    // Attributes
    private final int customerId;
    private String fullName;
    private String email;

    private final List<Integer> accountIds;

    private static int nextId = 1;

    // Contructor
    public Customer(String fullName, String email){

        this.fullName = fullName;
        this.email = email;

        this.customerId = nextId++;

        this.accountIds = new ArrayList<>();
    }

    // Getters
    public int getCustomerId() {
        return customerId;
    }

    public String getEmail() {
        return email;
    }

    public String getFullName() {
        return fullName;
    }

    //Setters
    public void setFullName(String name) {
        this.fullName = validateName(name);
    }

    public void setEmail(String email) {
        this.email = validateEmail(email);
    }

    // Get account Ids
    public List<Integer> getAccountIds(){
        return Collections.unmodifiableList(
                new ArrayList<>(accountIds)
        );
    }

    // Add an account ID to the customer
    public void addAccountId(int accountId){

        if(accountId <= 0){
            throw new IllegalArgumentException(
                    "Account ID must be positive."
            );
        }

        if(!accountIds.contains(accountId)) {
            accountIds.add(accountId);
        }
    }

    // validation methods
    private static String validateName(String name){

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Customer name cannot be empty."
            );
        }

        return name.trim();
    }

    private static String validateEmail(String email) {

        if (email == null ||
                !email.trim().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            throw new IllegalArgumentException(
                    "Invalid email address."
            );
        }

        return email.trim();
    }
}