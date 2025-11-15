import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

public class CurrencyConverterGUI extends JFrame {

    private JComboBox<String> fromCurrency, toCurrency;
    private JTextField amountField;
    private JTextArea resultArea;
    private Map<String, Double> exchangeRates;

    public CurrencyConverterGUI() {
        setTitle("Currency Converter");
        setSize(1100, 950);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Initialize exchange rates (Offline mode)
        exchangeRates = new HashMap<>();
        exchangeRates.put("USD", 1.00);
        exchangeRates.put("INR", 83.20);
        exchangeRates.put("EUR", 0.94);
        exchangeRates.put("GBP", 0.80);
        exchangeRates.put("JPY", 149.50);
        exchangeRates.put("AUD", 1.55);

        // --- NORTH Panel (Title) ---
        JLabel titleLabel = new JLabel("Currency Converter", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(titleLabel, BorderLayout.NORTH);

        // --- CENTER Panel (Form elements) ---
        JPanel centerPanel = new JPanel(new GridLayout(4, 2, 8, 8));

        centerPanel.add(new JLabel("From Currency:"));
        fromCurrency = new JComboBox<>(exchangeRates.keySet().toArray(new String[0]));
        centerPanel.add(fromCurrency);

        centerPanel.add(new JLabel("To Currency:"));
        toCurrency = new JComboBox<>(exchangeRates.keySet().toArray(new String[0]));
        centerPanel.add(toCurrency);

        centerPanel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        centerPanel.add(amountField);

        JButton convertButton = new JButton("Convert");
        JButton clearButton = new JButton("Clear");
        centerPanel.add(convertButton);
        centerPanel.add(clearButton);

        add(centerPanel, BorderLayout.CENTER);

        // --- SOUTH Panel (Result area) ---
        resultArea = new JTextArea(6, 30);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(resultArea);
        add(scrollPane, BorderLayout.SOUTH);

        // --- BUTTON ACTIONS ---
        convertButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                convertCurrency();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                amountField.setText("");
                resultArea.setText("");
            }
        });
    }

    private void convertCurrency() {
        try {
            double amount = Double.parseDouble(amountField.getText());
            String from = (String) fromCurrency.getSelectedItem();
            String to = (String) toCurrency.getSelectedItem();

            double fromRate = exchangeRates.get(from);
            double toRate = exchangeRates.get(to);

            double convertedAmount = (amount / fromRate) * toRate;
            DecimalFormat df = new DecimalFormat("0.00");

            String result = "-----------------------------------------\n"
                    + "Converting " + df.format(amount) + " " + from + " → " + to + "\n"
                    + "Rate: 1 " + from + " = " + df.format(toRate / fromRate) + " " + to + "\n"
                    + "Converted Amount: " + df.format(convertedAmount) + " " + to + "\n"
                    + "-----------------------------------------\n";

            resultArea.append(result);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for amount!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new CurrencyConverterGUI().setVisible(true);
            }
        });
    }
}
