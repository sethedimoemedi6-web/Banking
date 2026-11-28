
//package yourpackage.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class TransferController {

    @FXML
    private TextField accountNumberField;

    @FXML
    private TextField amountField;

    @FXML
    private Button transferButton;

    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        messageLabel.setText("");
    }

    @FXML
    private void handleTransfer() {

        String accountNumber =
                accountNumberField.getText().trim();

        String amountText =
                amountField.getText().trim();

        if (accountNumber.isEmpty() || amountText.isEmpty()) {
            messageLabel.setText("Please complete all fields.");
            return;
        }

        try {
            double amount = Double.parseDouble(amountText);

            if (amount <= 0) {
                messageLabel.setText(
                        "Enter an amount greater than zero."
                );
                return;
            }

            // Connect your actual account transfer logic here.

            messageLabel.setText(
                    "Transfer details validated successfully."
            );

        } catch (NumberFormatException e) {
            messageLabel.setText(
                    "Please enter a valid amount."
            );
        }
    }
}

