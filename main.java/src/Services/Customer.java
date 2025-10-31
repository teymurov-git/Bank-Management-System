package Services;

public class Customer {
    private int id;
    private static int idCounter = 1;
    private String name;
    private String surname;
    private String email;
    private String phoneNumber;
    private double balance;


    private Customer(int id, String name, String surname, String email, String phoneNumber, double balance) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }

    public static Customer createCustomer(String name, String surname, String email, String phoneNumber, String channel, double balance) {
        Customer customer1 = new Customer(idCounter++, name, surname, email, phoneNumber, balance);
        return customer1;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdCounter() {
        return idCounter;
    }

    public void setIdCounter(int idCounter) {
        this.idCounter = idCounter;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance, double withdraw) {
        this.balance = balance - withdraw;
    }
    public void setBalance(double amount){
        this.balance = balance + amount;
    }

    @Override
    public String toString() {
        return "Services.Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", balance=" + balance +
                '}';
    }
}
