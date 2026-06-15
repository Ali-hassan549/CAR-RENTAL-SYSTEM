import javax.swing.*;
import java.awt.*;

public class RentCarFrame extends JFrame {
    private JComboBox<String> carBox;
    private JTextField daysField;
    private JTextArea billArea;
    private Color blackColor = new Color(25, 25, 25);
    private Color lightColor = new Color(240, 240, 240);
    private Color goldColor = new Color(218, 165, 32);

    public RentCarFrame(DashboardFrame dashboard) {

        setTitle("Rent Car");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(lightColor);

        JLabel title = new JLabel("Rent A Car", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(blackColor);
        title.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));
        add(title, BorderLayout.NORTH);

        // Form panel is used for input fields
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBackground(lightColor);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        carBox = new JComboBox<>();
        loadAvailableCars();

        daysField = new JTextField();

        formPanel.add(createLabel("Select Car:"));
        formPanel.add(carBox);

        formPanel.add(createLabel("Days:"));
        formPanel.add(daysField);

        JButton rentButton = new JButton("Rent And Generate Bill");
        styleButton(rentButton);
        rentButton.addActionListener(e -> rentCar(dashboard));

        formPanel.add(new JLabel(""));
        formPanel.add(rentButton);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(lightColor);
        centerPanel.add(formPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        // Bill will be shown here after renting a car
        billArea = new JTextArea(7, 30);
        billArea.setEditable(false);
        billArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        billArea.setBackground(Color.WHITE);
        billArea.setForeground(Color.BLACK);
        billArea.setCaretColor(Color.BLACK);
        billArea.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        billArea.setText("Bill will show here.");

        JScrollPane billScroll = new JScrollPane(billArea);
        billScroll.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        add(billScroll, BorderLayout.SOUTH);

        setVisible(true);
    }

    // This method gives color style to button
    private void styleButton(JButton button) {
        button.setBackground(goldColor);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
    }

    // This method creates labels with same color and font
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(blackColor);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return label;
    }

    // This method loads only available cars in combo box
    private void loadAvailableCars() {
        carBox.removeAllItems();

        for (Car car : RentalSystem.cars) {
            if (car.isAvailable()) {
                carBox.addItem(car.getId() + " - " + car.getName());
            }
        }
    }

    // This method rents the selected car and creates bill
    private void rentCar(DashboardFrame dashboard) {
        Car car = getSelectedCar();

        if (car == null) {
            JOptionPane.showMessageDialog(this, "No car available.");
            return;
        }

        int days;

        try {
            days = Integer.parseInt(daysField.getText());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Enter valid days.");
            return;
        }

        if (days <= 0) {
            JOptionPane.showMessageDialog(this, "Days must be greater than 0.");
            return;
        }

        double totalBill = car.getRentPerDay() * days;

        // After rent, car status becomes false means rented
        car.setAvailable(false);

        billArea.setText("Rent Bill\n");
        billArea.append("-----------------------------\n");
        billArea.append("Car: " + car.getName() + "\n");
        billArea.append("Days: " + days + "\n");
        billArea.append("Rent/Day: Rs. " + car.getRentPerDay() + "\n");
        billArea.append("Total Bill: Rs. " + totalBill + "\n");
        billArea.append("Status: Rented\n");

        JOptionPane.showMessageDialog(this, "Car rented successfully.");

        loadAvailableCars();
        dashboard.showCars();
    }

    // This method gets car object from selected combo box item
    private Car getSelectedCar() {
        if (carBox.getSelectedItem() == null) {
            return null;
        }

        String selected = carBox.getSelectedItem().toString();
        String carId = selected.split(" - ")[0];

        return RentalSystem.getCarById(carId);
    }
}
