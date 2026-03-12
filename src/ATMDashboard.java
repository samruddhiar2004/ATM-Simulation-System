import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ATMDashboard extends JFrame implements ActionListener {

    JLabel titleLabel;
    JButton balanceBtn, depositBtn, withdrawBtn, exitBtn;

    int accountNo;
    Connection con;

    ATMDashboard(int acc){

        accountNo = acc;
        con = DBConnection.getConnection();

        setTitle("Global Trust Bank ATM");
        setSize(400,350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(30,40,60));

        // Title
        titleLabel = new JLabel("ATM DASHBOARD");
        titleLabel.setBounds(120,20,200,30);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial",Font.BOLD,18));

        // Buttons
        balanceBtn = new JButton("Check Balance");
        depositBtn = new JButton("Deposit Money");
        withdrawBtn = new JButton("Withdraw Money");
        exitBtn = new JButton("Exit");

        balanceBtn.setBounds(120,80,160,35);
        depositBtn.setBounds(120,130,160,35);
        withdrawBtn.setBounds(120,180,160,35);
        exitBtn.setBounds(120,230,160,35);

        // Button Styles
        balanceBtn.setBackground(new Color(0,150,255));
        depositBtn.setBackground(new Color(0,180,120));
        withdrawBtn.setBackground(new Color(255,140,0));
        exitBtn.setBackground(Color.RED);

        balanceBtn.setForeground(Color.WHITE);
        depositBtn.setForeground(Color.WHITE);
        withdrawBtn.setForeground(Color.WHITE);
        exitBtn.setForeground(Color.WHITE);

        balanceBtn.setFocusPainted(false);
        depositBtn.setFocusPainted(false);
        withdrawBtn.setFocusPainted(false);
        exitBtn.setFocusPainted(false);

        balanceBtn.setFont(new Font("Arial",Font.BOLD,13));
        depositBtn.setFont(new Font("Arial",Font.BOLD,13));
        withdrawBtn.setFont(new Font("Arial",Font.BOLD,13));
        exitBtn.setFont(new Font("Arial",Font.BOLD,13));

        // Add listeners
        balanceBtn.addActionListener(this);
        depositBtn.addActionListener(this);
        withdrawBtn.addActionListener(this);
        exitBtn.addActionListener(this);

        panel.add(titleLabel);
        panel.add(balanceBtn);
        panel.add(depositBtn);
        panel.add(withdrawBtn);
        panel.add(exitBtn);

        add(panel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        try{

            // CHECK BALANCE
            if(e.getSource()==balanceBtn){

                String query="SELECT balance FROM users WHERE account_no=?";
                PreparedStatement pst=con.prepareStatement(query);
                pst.setInt(1,accountNo);

                ResultSet rs=pst.executeQuery();

                if(rs.next()){

                    JOptionPane.showMessageDialog(this,
                            "Your Current Balance: ₹ " + rs.getDouble("balance"),
                            "Balance Information",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }

            // DEPOSIT MONEY
            if(e.getSource()==depositBtn){

                String amount = JOptionPane.showInputDialog(this,
                        "Enter amount to deposit:");

                if(amount!=null){

                    double amt = Double.parseDouble(amount);

                    String query="UPDATE users SET balance=balance+? WHERE account_no=?";
                    PreparedStatement pst=con.prepareStatement(query);

                    pst.setDouble(1,amt);
                    pst.setInt(2,accountNo);

                    pst.executeUpdate();

                    JOptionPane.showMessageDialog(this,
                            "₹ "+amt+" Deposited Successfully");
                }
            }

            // WITHDRAW MONEY
            if(e.getSource()==withdrawBtn){

                String amount = JOptionPane.showInputDialog(this,
                        "Enter amount to withdraw:");

                if(amount!=null){

                    double amt = Double.parseDouble(amount);

                    String checkQuery="SELECT balance FROM users WHERE account_no=?";
                    PreparedStatement pst=con.prepareStatement(checkQuery);
                    pst.setInt(1,accountNo);

                    ResultSet rs=pst.executeQuery();

                    if(rs.next()){

                        double balance = rs.getDouble("balance");

                        if(balance < amt){

                            JOptionPane.showMessageDialog(this,
                                    "Insufficient Balance!");
                        } else {

                            String update="UPDATE users SET balance=balance-? WHERE account_no=?";
                            PreparedStatement pst2=con.prepareStatement(update);

                            pst2.setDouble(1,amt);
                            pst2.setInt(2,accountNo);

                            pst2.executeUpdate();

                            JOptionPane.showMessageDialog(this,
                                    "₹ "+amt+" Withdrawn Successfully");
                        }
                    }
                }
            }

            // EXIT
            if(e.getSource()==exitBtn){

                JOptionPane.showMessageDialog(this,
                        "Thank you for using Global Trust Bank ATM");

                System.exit(0);
            }

        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
}