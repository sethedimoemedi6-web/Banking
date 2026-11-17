import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * DATA STORAGE (in memory for now).
 * This is the ONLY class that will be replaced when we add JDBC.
 * Everything else (screens, rules) keeps calling these same methods.
 */
public class BankData {

    private static final Map<String, Customer> customers = new HashMap<>();
    private static final Map<String, String> passwords = new HashMap<>();
    private static final Map<String, List<Account>> accounts = new HashMap<>();
    private static final Map<String, List<String[]>> transactions = new HashMap<>();   // {title, subtitle, amountText}

    private static Customer currentCustomer;
    private static int nextAccountNumber = 100;

    private static String key(String email) {
        return email.trim().toLowerCase();
    }

    // ---------- customers ----------
    public static boolean emailExists(String email) {
        return customers.containsKey(key(email));
    }

    public static void saveCustomer(Customer customer, String password, Account... startingAccounts) {
        String k = key(customer.getEmail());
        customers.put(k, customer);
        passwords.put(k, password);
        accounts.put(k, new ArrayList<>(List.of(startingAccounts)));
        transactions.put(k, new ArrayList<>());
    }

    public static Customer findCustomer(String email) {
        return customers.get(key(email));
    }

    public static boolean passwordMatches(String email, String password) {
        return password.equals(passwords.get(key(email)));
    }

    // ---------- accounts ----------
    public static List<Account> getAccounts(Customer customer) {
        return accounts.get(key(customer.getEmail()));
    }

    public static String newAccountNumber() {
        return String.format("SAV-%04d", nextAccountNumber++);
    }

    // ---------- transactions ----------
    public static void addTransaction(Customer customer, String title, String subtitle, String amountText) {
        transactions.get(key(customer.getEmail())).add(0, new String[]{title, subtitle, amountText});
    }

    public static List<String[]> getTransactions(Customer customer) {
        return transactions.get(key(customer.getEmail()));
    }

    // ---------- who is logged in ----------
    public static Customer getCurrentCustomer() { return currentCustomer; }
    public static void setCurrentCustomer(Customer c) { currentCustomer = c; }

    // ---------- demo customer so you can test straight away ----------
    public static void loadDemoData() {
        Customer demo = new Customer("Individual", "Demo Customer", "Gaborone",
                "demo@nswazwi.bw", "71234567", "Next Of Kin");

        saveCustomer(demo, "demo123",
                new SavingsAccount("Demo Customer", "ID001", "SAV-0012", 18450.00,
                        LocalDate.now().plusMonths(12), LocalDate.now(), 18450.00, 0.05, 12),
                new ChequeAccount("Nswazwi Traders", "Gaborone", "Demo Customer", "ID001", "CHQ-0045", 6230.50),
                new InvestmentAccount("Demo Customer", "ID001", "INV-0007", 12000.00,
                        12000.00, 8.5, 500, LocalDate.now(), 24));
    }
}

