package Services;

import java.util.ArrayList;

public class WithdrawService {
    public static void withdrawMethod(ArrayList<Customer> customers, int senderID, double withdrawAmount, int receiverID){
        for(Customer customer : customers){
            if(customer.getId() == senderID){
                customer.setBalance(customer.getBalance(), withdrawAmount);
                System.out.println("Sender channel is " + customer.getId());
            }
        }
        for (Customer customer : customers){
            if(customer.getId() == receiverID){
                customer.setBalance(withdrawAmount);
                System.out.println("Receiver channel is " + customer.getId());
            }
        }
    }
}
