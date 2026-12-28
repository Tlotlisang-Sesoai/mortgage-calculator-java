public class MortgageCalculatorGUI extends JFrame {
    private JTextField loanAmountField;
    private JTextField interestRateField;
    private JTextField loanTermField;
    private JLabel monthlyPaymentLabel;
    
    public MortgageCalculatorGUI() {
        // Set up the frame
        setTitle("Mortgage Calculator");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Loan Amount
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Loan Amount (R):"), gbc);
        
        loanAmountField = new JTextField(15);
        gbc.gridx = 1;
        add(loanAmountField, gbc);
        
        // Annual Interest Rate
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Annual Interest Rate (%):"), gbc);
        
        interestRateField = new JTextField(15);
        gbc.gridx = 1;
        add(interestRateField, gbc);
        
        // Loan Term in Years
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Loan Term (Years):"), gbc);
        
        loanTermField = new JTextField(15);
        gbc.gridx = 1;
        add(loanTermField, gbc);
        
        // Calculate Button
        JButton calculateButton = new JButton("Calculate");
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.CENTER;
        add(calculateButton, gbc);
        
        // Monthly Payment Label
        monthlyPaymentLabel = new JLabel("Monthly Payment: ");
        gbc.gridy = 4;
        add(monthlyPaymentLabel, gbc);
        
        // Reset Button
        JButton resetButton = new JButton("Reset");
        gbc.gridy = 5;
        add(resetButton, gbc);
        
        // Action listeners
        calculateButton.addActionListener(new CalculateButtonListener());
        resetButton.addActionListener(new ResetButtonListener());
    }
    
    private class CalculateButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                double loanAmount = Double.parseDouble(loanAmountField.getText());
                double annualInterestRate = Double.parseDouble(interestRateField.getText());
                int loanTermYears = Integer.parseInt(loanTermField.getText());
                
                double monthlyInterestRate = (annualInterestRate / 100) / 12;
                int numberOfMonthlyPayments = loanTermYears * 12;
                
                double monthlyPayment = (loanAmount * monthlyInterestRate) /
                        (1 - Math.pow(1 + monthlyInterestRate, -numberOfMonthlyPayments));
                
                DecimalFormat df = new DecimalFormat("###,###.##");
                monthlyPaymentLabel.setText("Monthly Payment: R " + df.format(monthlyPayment));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Please enter valid numeric values.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private class ResetButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            loanAmountField.setText("");
            interestRateField.setText("");
            loanTermField.setText("");
            monthlyPaymentLabel.setText("Monthly Payment: ");
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MortgageCalculatorGUI().setVisible(true);
            }
        });
    }
}
