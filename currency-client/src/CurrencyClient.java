import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class CurrencyClient extends JFrame {

    private JTextField amountField, result;
    private JComboBox<String> conversion;
    private JButton convert;

    public CurrencyClient() {
        setTitle("Currency Exchange Client");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 20, 20));

        Color c = new Color(230, 230, 250);
        getContentPane().setBackground(c);

        JLabel amountLabel = new JLabel("Enter Amount:");
        amountField = new JTextField();

        JLabel conversionLabel = new JLabel("Select Conversion:");
        conversion = new JComboBox<>(new String[]{
                "USD to GBP", "GBP to USD", "EUR to GBP", "GBP to EUR"
        });

        JLabel resultLabel = new JLabel("Result:");
        result = new JTextField();
        result.setEditable(false);

        convert = new JButton("Convert");
        convert.addActionListener(this::convert);

        add(amountLabel);
        add(amountField);
        add(conversionLabel);
        add(conversion);
        add(resultLabel);
        add(result);
        add(new JLabel());
        add(convert);
    }

    private void convert(ActionEvent e) {
        try {
            double amount = Double.parseDouble(amountField.getText());
            String selected = ((String) conversion.getSelectedItem());

            String endpoint;
            switch (selected) {
                case "USD to GBP":
                    endpoint = "usd-to-gbp";
                    break;
                case "GBP to USD":
                    endpoint = "gbp-to-usd";
                    break;
                case "EUR to GBP":
                    endpoint = "eur-to-gbp";
                    break;
                default:
                    endpoint = "gbp-to-eur";
            }

            String urlStr = String.format(
                    "https://currency-webservice.azurewebsites.net/currency/%s?amount=%s",
                    endpoint, amount
            );

            String response = sendGet(urlStr);
            result.setText(response.trim());

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid amount", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String sendGet(String urlStr) throws Exception {
        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        String response = in.readLine();
        in.close();
        conn.disconnect();

        return response;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CurrencyClient().setVisible(true));
    }
}
