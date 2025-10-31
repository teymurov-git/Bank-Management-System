package Services;

import Interfaces.*;

import java.util.ArrayList;
import java.util.Scanner;

public class SearchCustomerService implements SearchCustomer {
    private static final SearchCustomerService instance = new SearchCustomerService();

    private SearchCustomerService() {}

    public static SearchCustomerService getInstance() {
        return instance;
    }

    @Override
    public Customer searchById(ArrayList<Customer> customers, int id){
        Scanner sc = new Scanner(System.in);
        for(Customer customer : customers){
            if(customer.getId() == id){
                return customer;
            }
        }
        return null;
    }
    @Override
    public Customer searchByName(ArrayList<Customer> customers, String name){
        Scanner sc = new Scanner(System.in);
        String searchingName = sc.nextLine();
        for(Customer customer : customers) {
            if (searchingName.equalsIgnoreCase(customer.getName())) {
                return customer;
            }
        }
        return null;
    }
}
