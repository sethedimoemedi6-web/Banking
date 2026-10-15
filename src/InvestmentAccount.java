import java.time.Clock;
import java.time.LocalDate;

public class InvestmentAccount extends Account implements InterestCalculator{

    private double principal;
    private double interestRate;
    final double  minimumOpeningBalance = 500;
    private int termMonths;
    private LocalDate startDate = LocalDate.now();

    public InvestmentAccount(String ownerName,String ownerId,String accountNumber ,double balance,  double principal, double interestRate,double minimumOpeningBalance,LocalDate startDate, int termMonths) {
        super(ownerName,ownerId,accountNumber,balance);

        if(principal< 500){
            throw new IllegalArgumentException("Principal must be greater than or equal to 500");
        }
        this.principal = principal;
        this.interestRate = interestRate;
        this.termMonths = termMonths;
        this.startDate = LocalDate.now(Clock.systemDefaultZone());


    }
    public double getPrincipal() {
        return principal;
    }
    public double getInterestRate() {
        return interestRate;
    }
    public int getTermMonths() {
        return termMonths;
    }
    public LocalDate getStartDate() {
        return startDate;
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
        return "----------Investment Account--------"+ "\n"+
                "OWNERNAME : "+this.ownerName+"\n"+
                "OWNERID : "+this.ownerId+"\n"+
                "ACCOUNTNUMBER : "+this.accountNumber+"\n"+
                "BALANCE : "+this.Balance+"\n"+
                "PRINCIPAL : "+this.principal+"\n"+
                "INTERESTRATE : "+this.interestRate+"\n"+
                "TERMMONTHS : "+this.termMonths+"\n"+
                "STARTDATE : "+this.startDate+"\n"+
                "TERMMONTHS : "+this.termMonths;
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


    @Override
    public double calculateInterest(double principal, double interestRate, int termMonths) {

        // Convert annual percentage rate to decimal
        double annualRate = interestRate / 100.0;

        // Convert annual rate to monthly rate
        double monthlyRate = annualRate / 12.0;

        // Compound interest calculation
        double finalAmount = principal * Math.pow(1 + monthlyRate, termMonths);

        // Return interest earned only
        return  finalAmount - principal;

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


