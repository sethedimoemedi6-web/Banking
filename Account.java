public  abstract class Account {

    public String ownerName;
    public String ownerId;
    public String accountNumber;
    public double Balance;

    public Account(String ownerName, String ownerId, String accountNumber, double Balance) {
        if(ownerName==null || ownerName.isEmpty()){
            throw new IllegalArgumentException("Owner name cannot be empty");}
        if(accountNumber==null || accountNumber.isEmpty()){
            throw new IllegalArgumentException("Account number cannot be empty");
        }
        this.ownerName = ownerName;
        this.ownerId = ownerId;
        this.accountNumber = accountNumber;
        this.Balance = Balance;
    }
public abstract void  deposit(double amount);

    public abstract String getDetails();


    public String getOwnerName() {
        return ownerName;
    }
    public String getOwnerId() {
        return ownerId;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public  double getBalance() {
        return Balance;
    }
}
