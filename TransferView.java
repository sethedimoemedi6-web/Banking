import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.List;

/**
 * BOUNDARY CLASS - controller for transfer-view.fxml.
 * Reads the form, asks BankService to do the transfer, shows the answer.
 */
public class TransferView {

    @FXML private ComboBox<String> fromBox;
    @FXML private ComboBox<String> toBox;
    @FXML private TextField amountField;
    @FXML private Label messageLabel;

    @FXML
    private void initialize() {
        fillChoices();
    }

    @FXML
    private void handleSend() {
        int fromIndex = fromBox.getSelectionModel().getSelectedIndex();
        int toIndex = toBox.getSelectionModel().getSelectedIndex();
        if (fromIndex < 0 || toIndex < 0) {
            showMessage("Please choose both accounts.", false);
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amountField.getText().replace(",", "").trim());
        } catch (NumberFormatException e) {
            showMessage("Please enter a valid amount, for example 250.00", false);
            return;
        }

        List<Account> accounts = BankService.myAccounts();
        String error = BankService.transfer(accounts.get(fromIndex), accounts.get(toIndex), amount);

        if (error != null) {
            showMessage(error, false);
        } else {
            amountField.clear();
            fillChoices();   // balances changed, so refresh the dropdown text
            showMessage("Transfer successful.", true);
        }
    }

    @FXML
    private void handleBack() {
        SceneSwitcher.switchTo("dashboard-view.fxml");
    }

    private void fillChoices() {
        int from = fromBox.getSelectionModel().getSelectedIndex();
        int to = toBox.getSelectionModel().getSelectedIndex();

        List<String> labels = new ArrayList<>();
        for (Account a : BankService.myAccounts()) labels.add(BankService.shortLabel(a));
        fromBox.getItems().setAll(labels);
        toBox.getItems().setAll(labels);

        if (from >= 0) fromBox.getSelectionModel().select(from);
        if (to >= 0) toBox.getSelectionModel().select(to);
    }

    private void showMessage(String text, boolean success) {
        messageLabel.getStyleClass().setAll(success ? "success-label" : "error-label");
        messageLabel.setText(text);
        messageLabel.setVisible(true);
        messageLabel.setManaged(true);
    }
}

