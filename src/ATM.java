import java.sql.*;
import java.util.Scanner;

public class ATM {

    Scanner sc = new Scanner(System.in);
    Connection con = DBConnection.getConnection();

    String bankName = "Global Trust Bank";

    public void login() {

        try {

            System.out.println("=================================");
            System.out.println(" Welcome to " + bankName + " ATM ");
            System.out.println("=================================");

            System.out.print("Enter Account Number: ");
            int acc = sc.nextInt();

            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();

            String query = "SELECT * FROM users WHERE account_no=? AND pin=?";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, acc);
            pst.setInt(2, pin);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                System.out.println("\nLogin Successful ✅");
                System.out.println("Welcome " + rs.getString("name"));

                menu(acc);

            } else {

                System.out.println("❌ Invalid Account Number or PIN");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void menu(int acc) {

        int choice;

        do {

            System.out.println("\n==============================");
            System.out.println("        ATM MENU");
            System.out.println("==============================");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    checkBalance(acc);
                    break;

                case 2:
                    deposit(acc);
                    break;

                case 3:
                    withdraw(acc);
                    break;

                case 4:
                    System.out.println("\nThank you for using " + bankName + " ATM 🙏");
                    break;

                default:
                    System.out.println("Invalid Choice");

            }

        } while (choice != 4);

    }

    public void checkBalance(int acc) {

        try {

            String query = "SELECT balance FROM users WHERE account_no=?";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, acc);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                System.out.println("💰 Current Balance: ₹" + rs.getDouble("balance"));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void deposit(int acc) {

        try {

            System.out.print("Enter amount to deposit: ");
            double amt = sc.nextDouble();

            String query = "UPDATE users SET balance = balance + ? WHERE account_no=?";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setDouble(1, amt);
            pst.setInt(2, acc);

            pst.executeUpdate();

            System.out.println("✅ Amount deposited successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void withdraw(int acc) {

        try {

            System.out.print("Enter amount to withdraw: ");
            double amt = sc.nextDouble();

            String checkQuery = "SELECT balance FROM users WHERE account_no=?";
            PreparedStatement pst = con.prepareStatement(checkQuery);

            pst.setInt(1, acc);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                double balance = rs.getDouble("balance");

                if (balance < amt) {

                    System.out.println("❌ Insufficient Balance");

                } else {

                    String updateQuery = "UPDATE users SET balance = balance - ? WHERE account_no=?";
                    PreparedStatement pst2 = con.prepareStatement(updateQuery);

                    pst2.setDouble(1, amt);
                    pst2.setInt(2, acc);

                    pst2.executeUpdate();

                    System.out.println("✅ Withdrawal Successful");

                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}