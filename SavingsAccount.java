import java.time.Clock;
import java.time.LocalDate;
public class SavingsAccount extends Account implements InterestCalculator{

    private LocalDate maturityDate;
    private LocalDate startDate;
    private double principal;
    private double interestRate;
    private int termMonths;

    public SavingsAccount(String ownerName,String ownerId,String accountNumber, double Balance, LocalDate maturityDate,LocalDate startDate,double principal, double interestRate, int termMonths) {
        super( ownerName,ownerId, accountNumber, Balance);

        if(maturityDate == null|| maturityDate.isBefore(LocalDate.now())){
            throw new IllegalArgumentException("Invalid maturity date");
        }
        if (startDate == null||startDate.isBefore(LocalDate.now())){
            throw new IllegalArgumentException("Invalid start date it cannot be in the past");
        }

        this.maturityDate = startDate.plusMonths(termMonths);
        this.startDate = LocalDate.now(Clock.systemDefaultZone());
        this.principal = principal;
        this.interestRate = interestRate;
        this.termMonths = termMonths;
    }

    public LocalDate getMaturityDate() {
        return maturityDate;
    }
    public LocalDate getStartDate() {
        return startDate;
    }
    public double getPrincipal() {
        return principal;
    }
    public double getRate() {
        return interestRate;
    }
    public int getTermMonths() {
        return termMonths;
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
        return "Savings Account"+
                "OwnerName:"+this.ownerName+"\n"+
                "OwnerID:"+this.ownerId+"\n"+
                "AccountNumber:"+this.accountNumber+"\n"+
                "Balance:"+this.Balance+"\n"+
                "Maturity Date"+this.maturityDate+"\n"+
                "Principal:"+this.principal+"\n"+
                "Rate:"+this.interestRate+"\n"+
                "Term Months:"+this.termMonths;
    }
    @Override
    public double calculateInterest(double balance, double interestRate, int months) {
        // Formula: Principal * Rate * Time (converted to years)
        return balance * interestRate * (months / 12.0);
    }
    public void renewTerm(LocalDate currentSystemDate,double rate){
        if(currentSystemDate.isBefore(this.maturityDate)){
            System.out.println("You can't renew term before the maturity date"+this.maturityDate);
            return ;
        }
        double interestEarned = calculateInterest(this.Balance, this.interestRate, this.termMonths);

        this.Balance += interestEarned;
        this.startDate = this.maturityDate;
        this.maturityDate = this.startDate.plusMonths(this.termMonths);

        System.out.println("✅ Term renewed successfully "+this.Balance+"As the initial balance for the new term");

    }

}
