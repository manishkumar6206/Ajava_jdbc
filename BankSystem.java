import java.sql.*;
import java.util.Scanner;

/* ================= DATABASE CONNECTION ================= */
class DBConnection {

    static String url = "jdbc:mysql://localhost:3306/bank_management";
    static String user = "root";
    static String pass = "manish"; // change this

    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}

/* ================= CUSTOMER SERVICE ================= */
class CustomerService {

    public static void addCustomer() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        try {
            Connection con = DBConnection.getConnection();
            String sql =
                    "INSERT INTO customer(name,address,phone,email) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, address);
            ps.setString(3, phone);
            ps.setString(4, email);

            ps.executeUpdate();
            System.out.println("✅ Customer added successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

/* ================= ACCOUNT SERVICE ================= */
class AccountService {

    public static void createAccount() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Customer ID: ");
        int customerId = sc.nextInt();

        System.out.print("Enter Account Type (SAVINGS/CURRENT): ");
        String type = sc.next();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        try {
            Connection con = DBConnection.getConnection();
            String sql =
                    "INSERT INTO account(customer_id, account_type, balance) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, customerId);
            ps.setString(2, type);
            ps.setDouble(3, balance);

            ps.executeUpdate();
            System.out.println("✅ Account created successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

/* ================= TRANSACTION SERVICE ================= */
class TransactionService {

    public static void deposit() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account No: ");
        int accNo = sc.nextInt();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        try {
            Connection con = DBConnection.getConnection();

            String updateBalance =
                    "UPDATE account SET balance = balance + ? WHERE account_no = ?";
            PreparedStatement ps1 = con.prepareStatement(updateBalance);
            ps1.setDouble(1, amount);
            ps1.setInt(2, accNo);
            ps1.executeUpdate();

            String insertTxn =
                    "INSERT INTO transaction_details(account_no, txn_type, amount) VALUES(?,?,?)";
            PreparedStatement ps2 = con.prepareStatement(insertTxn);
            ps2.setInt(1, accNo);
            ps2.setString(2, "DEPOSIT");
            ps2.setDouble(3, amount);
            ps2.executeUpdate();

            System.out.println("✅ Deposit successful");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}