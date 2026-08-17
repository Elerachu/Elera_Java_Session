public class Account {
    private int accountNumber;
    private String accountName;
    private String email;
    private double amount;

    public void setAccountNumber(int n) { this.accountNumber = n; }
    public void setAccountName(String n){ this.accountName = n; }
    public void setEmail(String e)      { this.email = e; }
    public void setAmount(double a)     { this.amount = a; }

    public int getAccountNumber()  { return accountNumber; }
    public String getAccountName() { return accountName; }
    public String getEmail()       { return email; }
    public double getAmount()      { return amount; }
}
