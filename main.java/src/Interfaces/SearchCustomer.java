package Interfaces;

import Services.Customer;

import java.util.ArrayList;

public interface SearchCustomer {
    Customer searchById(ArrayList<Customer> customers, int id);
    Customer searchByName(ArrayList<Customer> customers, String name);
}
