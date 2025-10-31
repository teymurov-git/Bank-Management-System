package Services;

import java.util.ArrayList;
import java.util.Scanner;

public class CreateCustomerService {
    public static ArrayList<Customer> createCustomers(int count) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Customer> customers = new ArrayList<>();

        for (int i = 1; i <= count; i++) {
            System.out.println();
            System.out.println();
            System.out.println("Please enter information for customer " + i + ":");

            System.out.print("Name >> ");
            String name = sc.nextLine();

            System.out.print("Surname >> ");
            String surname = sc.nextLine();

            System.out.print("Email >> ");
            String email = sc.nextLine();

            System.out.print("Card Number >> ");
            String card = sc.nextLine();

            System.out.print("Phone Number >> ");
            String phone = sc.nextLine();

            System.out.print("Balance >> ");
            double balance = sc.nextDouble();
            sc.nextLine();

            Customer customer = Customer.createCustomer(name, surname, email, card, phone, balance);
            customers.add(customer);
        }

        return customers;
    }
}
