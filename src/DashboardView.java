import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextInputDialog;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * BOUNDARY CLASS - controller for dashboard-view.fxml.
 * Shows what BankService gives it and passes the user's actions back.
 */
public class DashboardView {

    @FXML private Label greetingLabel;
    @FXML private Label nameLabel;
    @FXML private Label totalLabel;
    @FXML private Label countLabel;
    @FXML private ListView<String> accountList;
    @FXML private ListView<String> transactionList;

    /** Runs automatically when the screen loads. */
    @FXML
    private void initialize() {
        int hour = LocalTime.now().getHour();
        greetingLabel.setText(hour < 12 ? "Good morning" : hour < 18 ? "Good afternoon" : "Good evening");
        nameLabel.setText(BankService.currentCustomer().getName());

        totalLabel.setText(BankService.money(BankService.totalBalance()));
        countLabel.setText(BankService.myAccounts().size() + " account(s)");

        accountList.getItems().clear();
        for (Account a : BankService.myAccounts()) {
            accountList.getItems().add(BankService.describe(a));
        }

        transactionList.getItems().clear();
        List<String[]> recent = BankService.myTransactions();
        if (recent.isEmpty()) {
            transactionList.getItems().add("No transactions yet");
        } else {
            for (int i = 0; i < Math.min(5, recent.size()); i++) {
                transactionList.getItems().add(BankService.describeTransaction(recent.get(i)));
            }
        }
    }

    @FXML
    private void handleSend() {
        SceneSwitcher.switchTo("transfer-view.fxml");
    }

    @FXML
    private void handleLogout() {
        BankService.logout();
        SceneSwitcher.switchTo("welcome-view.fxml");
    }

    @FXML
    private void handleAccountClicked() {
        int index = accountList.getSelectionModel().getSelectedIndex();
        if (index < 0) return;
        Account a = BankService.myAccounts().get(index);
        show(Alert.AlertType.INFORMATION, BankService.typeName(a), a.getDetails());
    }

    @FXML
    private void handleAddMoney() {
        List<String> labels = new ArrayList<>();
        for (Account a : BankService.myAccounts()) labels.add(BankService.shortLabel(a));

        ChoiceDialog<String> pick = new ChoiceDialog<>(labels.get(0), labels);
        pick.setTitle("Add Money");
        pick.setHeaderText("Choose the account to add money to");
        Optional<String> chosen = pick.showAndWait();
        if (chosen.isEmpty()) return;
        Account account = BankService.myAccounts().get(labels.indexOf(chosen.get()));

        TextInputDialog ask = new TextInputDialog();
        ask.setTitle("Add Money");
        ask.setHeaderText("Amount to add (BWP)");
        Optional<String> typed = ask.showAndWait();
        if (typed.isEmpty()) return;

        double amount;
        try {
            amount = Double.parseDouble(typed.get().replace(",", "").trim());
        } catch (NumberFormatException e) {
            show(Alert.AlertType.ERROR, "Add Money", "Please enter a valid amount, for example 250.00");
            return;
        }

        String error = BankService.deposit(account, amount);
        if (error != null) {
            show(Alert.AlertType.ERROR, "Add Money", error);
        } else {
            initialize();   // refresh the numbers on screen
        }
    }

    private void show(Alert.AlertType type, String title, String text) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(text);
        alert.showAndWait();
    }
}

