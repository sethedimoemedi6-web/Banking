import java.time.LocalDate;
import java.util.List;

/**
 * BANK RULES (the "control" layer).
 * Screens call these methods. Methods that can fail return an error message,
 * or null when everything worked.
 */
public class BankService {

    // ===================== SIGN UP / LOG IN =====================

    public static String signUp(String name, String email, String phone, String address,
                                String nextOfKin, String password, String confirm) {
        if (name.isEmpty() || email.isEmpty() || phone.isEmpty()
                || address.isEmpty() || nextOfKin.isEmpty() || password.isEmpty()) {
            return "Please fill in every field.";
        }
        if (password.length() < 6) return "Password must be at least 6 characters.";
        if (!password.equals(confirm)) return "Passwords do not match.";
        if (BankData.emailExists(email)) return "An account with that email already exists.";

        Customer customer;
        try {
            customer = new Customer("Individual", name, address, email, phone, nextOfKin);
        } catch (IllegalArgumentException e) {
            String msg = e.getMessage();
            return (msg == null || msg.isEmpty()) ? "Phone number must be exactly 8 digits." : msg;
        }

        // Every new customer starts with one savings account.
        String number = BankData.newAccountNumber();
        Account first = new SavingsAccount(name, "ID-" + number, number, 0.0,
                LocalDate.now().plusMonths(12), LocalDate.now(), 0.0, 0.05, 12);

        BankData.saveCustomer(customer, password, first);
        BankData.setCurrentCustomer(customer);
        return null;
    }

    public static String login(String email, String password) {
        if (email.isEmpty() || password.isEmpty()) return "Please enter your email and password.";
        Customer c = BankData.findCustomer(email);
        if (c == null || !BankData.passwordMatches(email, password)) return "Incorrect email or password.";
        BankData.setCurrentCustomer(c);
        return null;
    }

    public static void logout() {
        BankData.setCurrentCustomer(null);
    }

    // ===================== READING THE CURRENT CUSTOMER =====================

    public static Customer currentCustomer() { return BankData.getCurrentCustomer(); }

    public static List<Account> myAccounts() { return BankData.getAccounts(currentCustomer()); }

    public static List<String[]> myTransactions() { return BankData.getTransactions(currentCustomer()); }

    public static double totalBalance() {
        double total = 0;
        for (Account a : myAccounts()) total += a.getBalance();
        return total;
    }

    // ===================== MONEY MOVEMENT =====================

    public static String deposit(Account account, double amount) {
        if (!Double.isFinite(amount) || amount <= 0) return "The amount must be greater than zero.";
        double before = account.getBalance();
        account.deposit(amount);
        if (Math.abs(account.getBalance() - (before + amount)) > 0.005) return "Deposit failed.";
        BankData.addTransaction(currentCustomer(), "Deposit", account.getAccountNumber(), "+ " + money(amount));
        return null;
    }

    public static String transfer(Account from, Account to, double amount) {
        if (from == to) return "Please choose two different accounts.";
        if (!Double.isFinite(amount) || amount <= 0) return "The amount must be greater than zero.";

        // Only accounts that implement Withdrawable allow money to be taken out.
        //if (!(from instanceof Withdrawable source)) {
        //  return "A " + typeName(from) + " does not allow withdrawals, so money cannot be sent from it.";


        double before = from.getBalance();
        // source.withdraw(amount);
        if (Math.abs(from.getBalance() - (before - amount)) > 0.005) {
            return "Transfer failed. Check the balance and the account's rules "
                    + "(an investment account cannot go below 500).";
        }

        to.deposit(amount);
        BankData.addTransaction(currentCustomer(), "Transfer to " + to.getAccountNumber(),
                "From " + from.getAccountNumber(), money(amount));
        return null;
    }

    // ===================== TEXT FORMATTING FOR THE SCREENS =====================

    public static String money(double v) { return String.format("P %,.2f", v); }

    public static String typeName(Account a) {
        if (a instanceof SavingsAccount) return "Savings Account";
        if (a instanceof ChequeAccount) return "Cheque Account";
        if (a instanceof InvestmentAccount) return "Investment Account";
        //if (a instanceof CryptoAccount) return "Crypto Account";
        return "Account";
    }

    public static String describe(Account a) {
        return typeName(a) + "\n" + a.getAccountNumber() + "   -   " + money(a.getBalance());
    }

    public static String shortLabel(Account a) {
        return typeName(a) + " - " + a.getAccountNumber() + "  (" + money(a.getBalance()) + ")";
    }

    public static String describeTransaction(String[] t) {
        return t[0] + "     " + t[2] + "\n" + t[1];
    }
}

