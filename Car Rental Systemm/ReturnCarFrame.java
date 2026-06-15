import javax.swing.*;
import java.awt.*;

public class ReturnCarFrame extends JFrame {
    private JComboBox<String> carBox;
    private JTextArea billArea;
    private Color blackColor = new Color(25, 25, 25);
    private Color lightColor = new Color(240, 240, 240);
    private Color goldColor = new Color(218, 165, 32);

    public ReturnCarFrame(DashboardFrame dashboard) {

        setTitle("Return Car");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(lightColor);

        JLabel title = new JLabel("Return Car", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(blackColor);
        title.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));
        add(title, BorderLayout.NORTH);

        // Form panel is used for input fields
        JPanel formPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        formPanel.setBackground(lightColor);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        carBox = new JComboBox<>();
        loadRentedCars();

        formPanel.add(createLabel("Select Rented Car:"));
        formPanel.add(carBox);

        JButton returnButton = new JButton("Return And Generate Bill");
        styleButton(returnButton);
        returnButton.addActionListener(e -> returnCar(dashboard));

        formPanel.add(new JLabel(""));
        formPanel.add(returnButton);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(lightColor);
        centerPanel.add(formPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        // Return bill will be shown here
        billArea = new JTextArea(7, 30);
        billArea.setEditable(false);
        billArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        billArea.setBackground(Color.WHITE);
        billArea.setForeground(Color.BLACK);
        billArea.setCaretColor(Color.BLACK);
        billArea.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        billArea.setText("Return bill will show here.");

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

    // This method loads only rented cars in combo box
    private void loadRentedCars() {
        carBox.removeAllItems();

        for (Car car : RentalSystem.cars) {
            if (!car.isAvailable()) {
                carBox.addItem(car.getId() + " - " + car.getName());
            }
        }
    }

    // This method returns selected car and creates return bill
    private void returnCar(DashboardFrame dashboard) {
        Car car = getSelectedCar();

        if (car == null) {
            JOptionPane.showMessageDialog(this, "No rented car found.");
            return;
        }

        // After return, car status becomes true means available
        car.setAvailable(true);

        billArea.setText("Return Bill\n");
        billArea.append("-----------------------------\n");
        billArea.append("Car: " + car.getName() + "\n");
        billArea.append("Status: Returned\n");

        JOptionPane.showMessageDialog(this, "Car returned successfully.");

        loadRentedCars();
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
