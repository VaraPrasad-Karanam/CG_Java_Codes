package ATMSoftwareSystem;

public class Account {
    private String userName;
    private String location;
    private String accountNumber;
    private String pin;
    private double balance;

    // Constructor
    public Account(String userName, String location,
                   String accountNumber, String pin,
                   double balance) {
        this.userName = userName;
        this.location = location;
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    // Getters
    public String getUserName() {
        return userName;
    }

    public String getLocation() {
        return location;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    // Setters
    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Display Details
    public void displayDetails() {
        System.out.println("Username      : " + userName);
        System.out.println("Location      : " + location);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance       : " + balance);
    }
}