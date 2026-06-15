import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.net.URL;

public class LoginFrame extends JFrame {

    public LoginFrame() {

        setTitle("Car Rental System - Login");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Background image
        Image bgImage = null;

        try {
            File imageFile = new File("car.jpg");

            if (imageFile.exists() && imageFile.length() > 0) {
                bgImage = new ImageIcon("car.jpg").getImage();
            } else {
                bgImage = new ImageIcon(
                        new URL("https://images.unsplash.com/photo-1663433340126-1868f62ca7a8?q=80&w=1170&auto=format&fit=crop")
                ).getImage();
            }
        } catch (Exception e) {
            System.out.println("Image load error: " + e.getMessage());
        }

        Image finalBgImage = bgImage;

        JPanel bgPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                if (finalBgImage != null) {
                    g.drawImage(finalBgImage, 0, 0, getWidth(), getHeight(), this);
                }

                g.setColor(new Color(0, 0, 0, 120));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        bgPanel.setLayout(new GridBagLayout());

        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(400, 320));
        panel.setBackground(new Color(0, 0, 0, 180));
        panel.setLayout(null);

        // TITLE
        JLabel title = new JLabel("CAR RENTAL LOGIN");
        title.setBounds(90, 20, 300, 30);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        // 👤 USERNAME LABEL (HIGHLIGHTED)
        JLabel userLabel = new JLabel("USERNAME");
        userLabel.setBounds(40, 70, 150, 20);
        userLabel.setForeground(new Color(241, 196, 15)); // yellow highlight
        userLabel.setFont(new Font("Arial", Font.BOLD, 12));

        JTextField user = new JTextField();
        user.setBounds(40, 95, 320, 35);
        user.setFont(new Font("Segoe UI", Font.BOLD, 16));
        user.setBackground(Color.WHITE);
        user.setForeground(Color.BLACK);
        user.setBorder(BorderFactory.createLineBorder(new Color(241, 196, 15), 2));

        // 🔑 PASSWORD LABEL (HIGHLIGHTED)
        JLabel passLabel = new JLabel("PASSWORD");
        passLabel.setBounds(40, 140, 150, 20);
        passLabel.setForeground(new Color(241, 196, 15)); // yellow highlight
        passLabel.setFont(new Font("Arial", Font.BOLD, 12));

        JPasswordField pass = new JPasswordField();
        pass.setBounds(40, 165, 320, 35);
        pass.setFont(new Font("Segoe UI", Font.BOLD, 16));
        pass.setBackground(Color.WHITE);
        pass.setForeground(Color.BLACK);
        pass.setBorder(BorderFactory.createLineBorder(new Color(241, 196, 15), 2));

        // LOGIN BUTTON
        JButton login = new JButton("LOGIN");
        login.setBounds(140, 230, 120, 35);
        login.setBackground(Color.YELLOW);
        login.setForeground(Color.BLACK);

        login.addActionListener(e -> {
            String username = user.getText().trim();

            if (username.isEmpty()) {
                username = "Admin";
            }

            new DashboardFrame(username);
            dispose();
        });

        panel.add(title);
        panel.add(userLabel);
        panel.add(user);
        panel.add(passLabel);
        panel.add(pass);
        panel.add(login);

        bgPanel.add(panel);

        setContentPane(bgPanel);
        setVisible(true);
    }
}
