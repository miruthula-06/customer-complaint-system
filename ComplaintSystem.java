import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ComplaintSystem extends JFrame implements ActionListener {

    JTextField txtName, txtEmail, txtPhone, txtType;
    JTextArea txtDesc;
    JLabel lblStatus;
    JButton btnSubmit, btnClear;

    // Database credentials
    final String URL = "jdbc:mysql://localhost:3306/complaintdb";
    final String USER = "root";
    final String PASS = "1616";

    ComplaintSystem() {
        setTitle("Customer Complaint Form");
        setSize(520, 520);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 248, 250));

        JLabel lblTitle = new JLabel("📝 Customer Complaint Form", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setBounds(50, 30, 400, 30);
        lblTitle.setForeground(new Color(25, 25, 112));
        add(lblTitle);

        // ===== Form Fields =====
        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(60, 90, 120, 25);
        lblName.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(180, 90, 240, 25);
        add(txtName);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(60, 130, 120, 25);
        lblEmail.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(180, 130, 240, 25);
        add(txtEmail);

        JLabel lblPhone = new JLabel("Phone:");
        lblPhone.setBounds(60, 170, 120, 25);
        lblPhone.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(lblPhone);

        txtPhone = new JTextField();
        txtPhone.setBounds(180, 170, 240, 25);
        add(txtPhone);

        JLabel lblType = new JLabel("Complaint Type:");
        lblType.setBounds(60, 210, 120, 25);
        lblType.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(lblType);

        txtType = new JTextField();
        txtType.setBounds(180, 210, 240, 25);
        add(txtType);

        JLabel lblDesc = new JLabel("Description:");
        lblDesc.setBounds(60, 250, 120, 25);
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(lblDesc);

        txtDesc = new JTextArea();
        txtDesc.setLineWrap(true);
        txtDesc.setWrapStyleWord(true);
        JScrollPane sp = new JScrollPane(txtDesc);
        sp.setBounds(180, 250, 240, 80);
        add(sp);

        // ===== Buttons =====
        btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(100, 360, 130, 35);
        btnSubmit.setBackground(new Color(46, 139, 87));
        btnSubmit.setForeground(Color.WHITE);
        btnSubmit.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnSubmit.addActionListener(this);
        add(btnSubmit);

        btnClear = new JButton("Clear");
        btnClear.setBounds(260, 360, 130, 35);
        btnClear.setBackground(new Color(220, 20, 60));
        btnClear.setForeground(Color.WHITE);
        btnClear.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnClear.addActionListener(this);
        add(btnClear);

        lblStatus = new JLabel("", SwingConstants.CENTER);
        lblStatus.setBounds(60, 420, 360, 25);
        lblStatus.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        lblStatus.setForeground(new Color(25, 25, 112));
        add(lblStatus);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSubmit) {
            String name = txtName.getText().trim();
            String email = txtEmail.getText().trim();
            String phone = txtPhone.getText().trim();
            String type = txtType.getText().trim();
            String desc = txtDesc.getText().trim();

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || type.isEmpty() || desc.isEmpty()) {
                lblStatus.setText("⚠️ Please fill all fields!");
                return;
            }

            String dateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO complaints (name, email, phone, type, description, datetime, status) VALUES (?, ?, ?, ?, ?, ?, 'Pending')");
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, phone);
                ps.setString(4, type);
                ps.setString(5, desc);
                ps.setString(6, dateTime);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Complaint submitted successfully!", "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                txtName.setText("");
                txtEmail.setText("");
                txtPhone.setText("");
                txtType.setText("");
                txtDesc.setText("");
                lblStatus.setText("✅ Submitted on: " + dateTime);

            } catch (Exception ex) {
                lblStatus.setText("❌ Database Error: " + ex.getMessage());
            }

        } else if (e.getSource() == btnClear) {
            txtName.setText("");
            txtEmail.setText("");
            txtPhone.setText("");
            txtType.setText("");
            txtDesc.setText("");
            lblStatus.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ComplaintSystem::new);
    }
}
