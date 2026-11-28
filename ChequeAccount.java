public class ChequeAccount extends Account {

    private String companyAddress;
    private String companyName;


    public ChequeAccount(String companyName, String companyAddress, String ownerName, String ownerId, String accountNumber, double Balance){
        super(ownerName,ownerId,accountNumber,Balance);

        if(companyName==null || companyName.isEmpty()){
            throw new IllegalArgumentException("Company Name cannot be empty");
        }
        if(companyAddress==null || companyAddress.isEmpty()){
            throw new IllegalArgumentException("Company Address cannot be empty");
        }
        this.companyName = companyName;
        this.companyAddress = companyAddress;
    }
    public String getCompanyAddress() {
        return companyAddress;
    }

    public String getCompanyName() {
        return companyName;
    }

    @Override
    public void deposit(double amount){
        if(amount<=0) {
            System.out.println("You can't deposit negative amount or nothing");
            return ;
        }this.Balance += amount;
        System.out.println("You have deposited "+amount+"The new balance is : "+this.Balance);
    }
    @Override
    public String getDetails() {
        return "ChequeAccount"+
                "OwnerName:"+this.ownerName+"\n"+
                "OwnerID:"+this.ownerId+"\n"+
                "AccountNumber:"+this.accountNumber+"\n"+
                "Balance:"+this.Balance+"\n"+
                "\nCompany Name: "+companyName+
                "\nCompany Address: "+companyAddress;
    }
    public void withdraw(double amount){

        if(amount<=0) {
            System.out.println("You can't withdraw negative amount or nothing");
        }
        if(this.Balance <= amount ){
            System.out.println("insufficient funds");

            if(this.Balance - amount < 500){
                System.out.println("Transaction denied these is an investment account it cannot go below 500");
            }
        }this.Balance -= amount;
        System.out.println("You have withdrawn "+amount+"The new balance is : "+this.Balance);
    }
    public void transfer(Account to, double amount) {
        if (to == null) {
            System.out.println("Transfer failed: destination account not found.");
        } else if (to == this) {
            System.out.println("Transfer failed: cannot transfer to the same account.");
        } else if (amount <= 0) {
            System.out.println("Transfer failed: amount must be greater than zero.");
        } else if (getBalance() < amount) {
            System.out.println("Transfer failed: insufficient funds.");
        } else {
            withdraw(amount);
            to.deposit(amount);
            System.out.println("Transferred " + amount + " from " + getAccountNumber()
                    + " to " + to.getAccountNumber());
        }
    }
}
