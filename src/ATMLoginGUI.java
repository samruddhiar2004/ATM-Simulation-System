import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ATMLoginGUI extends JFrame implements ActionListener {

    JLabel bankLabel, accLabel, pinLabel;
    JTextField accField;
    JPasswordField pinField;
    JButton loginButton;

    Connection con;

    ATMLoginGUI(){

        con = DBConnection.getConnection();

        setTitle("Global Trust Bank ATM");
        setSize(400,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(30,40,60));

        // Bank title
        bankLabel = new JLabel("GLOBAL TRUST BANK ATM");
        bankLabel.setBounds(60,20,300,30);
        bankLabel.setForeground(Color.WHITE);
        bankLabel.setFont(new Font("Arial",Font.BOLD,18));

        // Account label
        accLabel = new JLabel("Account Number");
        accLabel.setBounds(40,90,120,25);
        accLabel.setForeground(Color.WHITE);

        accField = new JTextField();
        accField.setBounds(180,90,150,25);

        // PIN label
        pinLabel = new JLabel("PIN");
        pinLabel.setBounds(40,130,120,25);
        pinLabel.setForeground(Color.WHITE);

        pinField = new JPasswordField();
        pinField.setBounds(180,130,150,25);

        // Login button
        loginButton = new JButton("LOGIN");
        loginButton.setBounds(140,190,120,35);
        loginButton.setBackground(new Color(0,150,255));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);

        loginButton.addActionListener(this);

        panel.add(bankLabel);
        panel.add(accLabel);
        panel.add(accField);
        panel.add(pinLabel);
        panel.add(pinField);
        panel.add(loginButton);

        add(panel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        try{

            int acc = Integer.parseInt(accField.getText());
            int pin = Integer.parseInt(pinField.getText());

            String query = "SELECT * FROM users WHERE account_no=? AND pin=?";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, acc);
            pst.setInt(2, pin);

            ResultSet rs = pst.executeQuery();

            if(rs.next()){

                JOptionPane.showMessageDialog(this,
                        "Welcome " + rs.getString("name"));

                new ATMDashboard(acc);
                dispose();

            }else{

                JOptionPane.showMessageDialog(this,
                        "Invalid Account Number or PIN");

            }

        }catch(Exception ex){
            ex.printStackTrace();
        }
    }

    public static void main(String args[]){
        new ATMLoginGUI();
    }
}