package max.lab5tipcalculator;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;

public class TipCalculatorController {

    private static final NumberFormat currency = NumberFormat.getCurrencyInstance();
    private static final NumberFormat percent = NumberFormat.getPercentInstance();

    private BigDecimal tipPercentage = new BigDecimal(0.15); // default 15%

    @FXML
    private TextField amountTextField;

    @FXML
    private Label tipPercentageLabel;

    @FXML
    private Slider tipPercentageSlider;

    @FXML
    private TextField tipTextField;

    @FXML
    private TextField totalTextField;

    // called automatically when the FXML loads
    public void initialize() {
        currency.setRoundingMode(RoundingMode.HALF_UP);
        percent.setMinimumFractionDigits(0);

        // bind tip percentage label text to slider value
        tipPercentageLabel.textProperty().bind(
                Bindings.createStringBinding(() ->
                                percent.format(tipPercentageSlider.getValue() / 100.0),
                        tipPercentageSlider.valueProperty())
        );

        // listener for slider changes
        tipPercentageSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            tipPercentage = BigDecimal.valueOf(newVal.doubleValue() / 100.0);
            calculateAndUpdate();
        });

        // listener for bill amount changes
        amountTextField.textProperty().addListener((obs, oldVal, newVal) -> calculateAndUpdate());
    }

    // perform the calculation automatically
    private void calculateAndUpdate() {
        try {
            if (amountTextField.getText().trim().isEmpty()) {
                tipTextField.clear();
                totalTextField.clear();
                return;
            }

            BigDecimal amount = new BigDecimal(amountTextField.getText().trim());
            BigDecimal tip = amount.multiply(tipPercentage);
            BigDecimal total = amount.add(tip);

            tipTextField.setText(currency.format(tip));
            totalTextField.setText(currency.format(total));
        } catch (NumberFormatException e) {
            tipTextField.setText("");
            totalTextField.setText("");
        }
    }
}
