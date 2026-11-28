import java.time.LocalDate;
import javafx.application.Application;
public class Main {
    public static void main(String[] args) {


        ChequeAccount ca = new ChequeAccount("huba pty tld","Francistown Central",
                "Huba Sethedi","56345566","ACC-001",1000000);
        ChequeAccount c = new ChequeAccount("Dula le mari ","Nswazwi",
                "Nyenyedzi","3463737","ACC-002",1000000);

        c.transfer(ca,500_000.00);

        System.out.println("Ca's balance is " + ca.getBalance());
    }
}