package source;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class AdminLogin extends JFrame implements ActionListener {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton backButton;

    public AdminLogin() {
        setTitle("Admin Login");
        setSize(1200, 710);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        JPanel panel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                try {
                    Image background = ImageIO.read(new File("/ALL IMAGES/admin.jpg"));
                    g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        };
        panel.setLayout(null);
        setContentPane(panel); // Set the custom panel as the content pane

        JLabel usernameLabel1 = new JLabel("Admin Login");
        usernameLabel1.setFont(new Font("Aharoni", Font.BOLD, 25));
        usernameLabel1.setForeground(Color.red);
        usernameLabel1.setBounds(855, 120, 300, 35);
        panel.add(usernameLabel1);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(730, 200, 150, 30);
        usernameLabel.setFont(new Font("Aharoni", Font.BOLD, 15));
        panel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(830, 200, 200, 30);
        panel.add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(730, 250, 80, 30);
        passwordLabel.setFont(new Font("Aharoni", Font.BOLD, 15));
        panel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(830, 250, 200, 30);
        panel.add(passwordField);

        loginButton = new JButton("Login");
        loginButton.setBounds(880, 310, 100, 30);
        loginButton.addActionListener(this);
        panel.add(loginButton);

        // Create back button
        backButton = new JButton("<");
        backButton.setFont(new Font("Aharoni", Font.BOLD, 20));
        backButton.setBounds(30, 20, 70, 25);
        backButton.addActionListener(this);
        panel.add(backButton);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == loginButton) {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

             if (username.equals("admin") && password.equals("admin")) {
					  JOptionPane.showMessageDialog(this, "Login Successful!"); 
                 UserData userDataPage = new UserData();				 // Create an instance of UserData
				 userDataPage.setVisible(true);
				 this.setVisible (false);
				 
			
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password. Please try again.");
            }
        } else if (ae.getSource() == backButton) {
            Home home = new Home();
			this.setVisible(false);
            home.setVisible(true);
            this.dispose();
        }
    }

}