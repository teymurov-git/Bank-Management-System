import Services.CreateCustomerService;
import Services.Customer;
import Services.SearchCustomerService;
import Services.WithdrawService;

import java.util.ArrayList;
import java.util.Scanner;

public class MainProcess {
    public static void MainProcess() {
        Scanner sc = new Scanner(System.in);
        ArrayList<Customer> customers = new ArrayList<>();

        while (true) {
            System.out.println("------🏦 Bank Menu ------");
            System.out.println("1️⃣ Create Customer 👤");
            System.out.println("2️⃣ Show All Customers 📋");
            System.out.println("3️⃣ Search Customer 🔍");
            System.out.println("4️⃣ Withdraw 💸");
            System.out.println("5️⃣ Exit 🚪");
            System.out.println();

            System.out.print("Enter your action >> ");
            int actionInput = sc.nextInt();
            sc.nextLine();

            switch (actionInput) {
                case 1:
                    ArrayList<Customer> newCustomers = CreateCustomerService.createCustomers(1);
                    customers.addAll(newCustomers);
                    System.out.println("Customer has been successfully added ✅\n");
                    break;

                case 2:
                    System.out.println();
                    System.out.println("------ All Customers ------");
                    if (customers.isEmpty()) {
                        System.out.println("No customers found. 📭\n");
                    } else {
                        for (Customer customer : customers) {
                            System.out.println(customer);
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("1. By Name");
                    System.out.println("2. By ID");
                    System.out.print("Your choice >> ");
                    int searchChoice = sc.nextInt();
                    if (customers.isEmpty()){
                        System.out.println("Customers not found...");
                    }
                    if(searchChoice == 1){
                        System.out.print("Enter the ID you want to search for >> ");
                        int searchID = sc.nextInt();
                        SearchCustomerService.getInstance().searchById(customers, searchID);
                    } else if (searchChoice == 2) {
                        System.out.print("Enter the name you want to search for >> ");
                        String searchName = sc.nextLine();
                        SearchCustomerService.getInstance().searchByName(customers, searchName);
                    }
                    break;

                case 4:
                    if (customers.isEmpty()) {
                        System.out.println("⚠️ No customers available for withdrawal.\n");
                        break;
                    }

                    System.out.print("Enter sender ID >> ");
                    int senderID = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter sender channel (SMS | Email) >> ");
                    String senderChannel = sc.nextLine();

                    System.out.print("Enter receiver ID >> ");
                    String receiverID = String.valueOf(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Enter receiver channel (SMS | Email) >> ");
                    String receiverChannel = sc.nextLine();

                    System.out.print("Enter withdraw amount >> ");
                    double withdrawAmount = sc.nextDouble();

                    WithdrawService.withdrawMethod(
                            customers,
                            senderID,
                            withdrawAmount,
                            Integer.parseInt(receiverID)
                    );

                    System.out.println("✅ Withdraw process was successful! (SMS->Email) 💸🎉\n");
                    break;

                case 5:
                    System.out.println("Exiting... 👋");
                    return;

                default:
                    System.out.println("No such selection exists 🚫\n");
            }
        }
    }
}