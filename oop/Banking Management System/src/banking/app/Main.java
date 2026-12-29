package banking.app;

import banking.model.Customer;

public class Main {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("     BANKING MANAGEMENT SYSTEM");
        System.out.println("======================================");

        System.out.println("Welcome to our Banking Application!\n\n");

        Customer customer1 =
                new Customer("MAI JORDAN", "maijordan111@gmail.com");

        Customer customer2 =
                new Customer("BONG SHALOM", "bongshalom237@gmail.com");


        System.out.println("Customer 1");
        System.out.println("ID: " + customer1.getCustomerId());
        System.out.println("Name: " + customer1.getFullName());
        System.out.println("Email: " + customer1.getEmail());

        System.out.println();

        System.out.println("Customer 2");
        System.out.println("ID: " + customer2.getCustomerId());
        System.out.println("Name: " + customer2.getFullName());
        System.out.println("Email: " + customer2.getEmail());


        // Add account IDs
        customer1.addAccountId(101);
        customer1.addAccountId(102);

        System.out.println();

        System.out.println(
                customer1.getFullName() + "'s accounts: are" + customer1.getAccountIds()
        );
    }
}