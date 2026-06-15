import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {
    private JTextArea carsArea;
    private Color blackColor = new Color(25, 25, 25);
    private Color lightColor = new Color(240, 240, 240);
    private Color goldColor = new Color(218, 165, 32);

    public DashboardFrame(String username) {

        setTitle("Car Rental Dashboard");
        setSize(850, 600);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(lightColor);

        // Top title of dashboard
        JLabel title = new JLabel("Car Rental System", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(blackColor);
        title.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));
        add(title, BorderLayout.NORTH);

        // Center panel contains user name and car list
        JPanel centerBox = new JPanel(new BorderLayout(10, 10));
        centerBox.setBackground(lightColor);
        centerBox.setBorder(BorderFactory.createEmptyBorder(15, 40, 10, 40));

        JLabel welcome = new JLabel("Welcome, " + username, SwingConstants.CENTER);
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 18));
        welcome.setForeground(blackColor);
        centerBox.add(welcome, BorderLayout.NORTH);

        carsArea = new JTextArea();
        carsArea.setEditable(false);
        carsArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        carsArea.setBackground(Color.WHITE);
        carsArea.setForeground(Color.BLACK);
        carsArea.setCaretColor(Color.BLACK);
        carsArea.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        // Scroll pane is used so car list can be seen easily
        JScrollPane scrollPane = new JScrollPane(carsArea);
        scrollPane.setPreferredSize(new Dimension(650, 280));
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

        // This panel keeps the car list in center
        JPanel listPanel = new JPanel(new GridBagLayout());
        listPanel.setBackground(lightColor);
        listPanel.add(scrollPane);
        centerBox.add(listPanel, BorderLayout.CENTER);

        add(centerBox, BorderLayout.CENTER);

        // Bottom buttons for rent and return screens
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(lightColor);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(8, 10, 15, 10));

        JButton rentButton = new JButton("Rent Car");
        JButton returnButton = new JButton("Return Car");
        styleButton(rentButton);
        styleButton(returnButton);

        rentButton.addActionListener(e -> new RentCarFrame(this));
        returnButton.addActionListener(e -> new ReturnCarFrame(this));

        buttonPanel.add(rentButton);
        buttonPanel.add(returnButton);

        add(buttonPanel, BorderLayout.SOUTH);

        showCars();
        setVisible(true);
    }

    // This method gives same color style to buttons
    private void styleButton(JButton button) {
        button.setBackground(goldColor);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(130, 35));
    }

    // This method shows all cars with available/rented status
    public void showCars() {
        carsArea.setText("ID   Car Name                    Rent/Day      Status\n");
        carsArea.append("-----------------------------------------------------------\n");

        for (Car car : RentalSystem.cars) {
            String status = car.isAvailable() ? "Available" : "Rented";

            carsArea.append(String.format("%-4s %-27s Rs. %-10.0f %s\n",
                    car.getId(),
                    car.getName(),
                    car.getRentPerDay(),
                    status));
        }
    }
}
