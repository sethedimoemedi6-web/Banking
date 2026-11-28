import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * DATA STORAGE.
 * STEP A: customers now live in the SQL Server Customer table (through CustomerDAO).
 * Accounts and transactions are STILL in memory. Step B moves them to the database too.
 */
public class BankData {

    private static final CustomerDAO customerDAO = new CustomerDAO();

    // still in memory for now
    private static final Map<String, List<Account>> accounts = new HashMap<>();
    private static final Map<String, List<String[]>> transactions = new HashMap<>();   // {title, subtitle, amountText}
    private static int nextAccountNumber = 100;

    private static Customer currentCustomer;

    private static String key(String email) {
        return email.trim().toLowerCase();
    }

    // ---------- customers (DATABASE) ----------
    public static boolean emailExists(String email) {
        return customerDAO.emailExists(email);
    }

    public static void saveCustomer(Customer customer, String password, Account... startingAccounts) {
        customerDAO.insert(customer, password);                               // goes into SQL Server
        accounts.put(key(customer.getEmail()), new ArrayList<>(List.of(startingAccounts)));   // memory
        transactions.put(key(customer.getEmail()), new ArrayList<>());
    }

    public static Customer findCustomer(String email) {
        return customerDAO.findByEmail(email);
    }

    public static boolean passwordMatches(String email, String password) {
        String stored = customerDAO.findPassword(email);
        return stored != null && stored.equals(password);
    }

    // ---------- accounts (memory for now) ----------
    public static List<Account> getAccounts(Customer customer) {
        return accounts.computeIfAbsent(key(customer.getEmail()), k -> new ArrayList<>());
    }

    public static String newAccountNumber() {
        return String.format("SAV-%04d", nextAccountNumber++);
    }

    // ---------- transactions (memory for now) ----------
    public static void addTransaction(Customer customer, String title, String subtitle, String amountText) {
        transactions.computeIfAbsent(key(customer.getEmail()), k -> new ArrayList<>())
                .add(0, new String[]{title, subtitle, amountText});
    }

    public static List<String[]> getTransactions(Customer customer) {
        return transactions.computeIfAbsent(key(customer.getEmail()), k -> new ArrayList<>());
    }

    // ---------- who is logged in ----------
    public static Customer getCurrentCustomer() { return currentCustomer; }
    public static void setCurrentCustomer(Customer c) { currentCustomer = c; }

    // ---------- demo customer (login: demo@nswazwi.bw / demo123) ----------
    public static void loadDemoData() {
        Customer demo = new Customer("Individual", "Demo Customer", "Gaborone",
                "demo@nswazwi.bw", "71234567", "Next Of Kin");

        // The demo customer goes into the database only the first time.
        if (!emailExists(demo.getEmail())) {
            customerDAO.insert(demo, "demo123");
        }

        // Its accounts are rebuilt in memory every time the app starts (until Step B).
        accounts.put(key(demo.getEmail()), new ArrayList<>(List.of(
                new SavingsAccount("Demo Customer", "ID001", "SAV-0012", 18450.00,
                        LocalDate.now().plusMonths(12), LocalDate.now(), 18450.00, 0.05, 12),
                new ChequeAccount("Nswazwi Traders", "Gaborone", "Demo Customer", "ID001", "CHQ-0045", 6230.50),
                new InvestmentAccount("Demo Customer", "ID001", "INV-0007", 12000.00,
                        12000.00, 8.5, 500, LocalDate.now(), 24))));
        transactions.putIfAbsent(key(demo.getEmail()), new ArrayList<>());
    }
}