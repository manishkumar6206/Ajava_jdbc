import java.sql.*;
import java.util.Scanner;

public class Ecommerceapp {

    // ===== DATABASE CONNECTION =====
    static Connection getCon() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/shop_db",
                "root",
                "manish");   // change password
    }

    // ===== ADD PRODUCT =====
    static void addProduct(String name,double price,int stock) throws Exception {
        Connection con = getCon();
        PreparedStatement ps =
                con.prepareStatement("INSERT INTO products VALUES(NULL,?,?,?)");
        ps.setString(1,name);
        ps.setDouble(2,price);
        ps.setInt(3,stock);
        ps.executeUpdate();
        con.close();
        System.out.println("Product Added");
    }

    // ===== ADD CUSTOMER =====
    static void addCustomer(String name,String email,String phone,String product)
            throws Exception {
        Connection con = getCon();
        PreparedStatement ps =
                con.prepareStatement(
                        "INSERT INTO customers VALUES(NULL,?,?,?,?)");
        ps.setString(1,name);
        ps.setString(2,email);
        ps.setString(3,phone);
        ps.setString(4,product);
        ps.executeUpdate();
        con.close();
        System.out.println("Customer Added");
    }

    // ===== TOTAL PRODUCTS =====
    static void totalProducts() throws Exception {
        Connection con = getCon();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM products");
        rs.next();
        System.out.println("Total Products: "+rs.getInt(1));
        con.close();
    }

    // ===== TOTAL CUSTOMERS =====
    static void totalCustomers() throws Exception {
        Connection con = getCon();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM customers");
        rs.next();
        System.out.println("Total Customers: "+rs.getInt(1));
        con.close();
    }

    // ===== CUSTOMERS BY PRODUCT =====
    static void customersByProduct(String product) throws Exception {
        Connection con = getCon();
        PreparedStatement ps =
                con.prepareStatement(
                        "SELECT name FROM customers WHERE product_ordered=?");
        ps.setString(1,product);
        ResultSet rs = ps.executeQuery();

        System.out.println("Customers who ordered "+product+":");
        boolean found=false;
        while(rs.next()){
            found=true;
            System.out.println(rs.getString(1));
        }
        if(!found) System.out.println("No Customer Found");
        con.close();
    }

    // ===== MAIN METHOD =====
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while(true){
            try{
                System.out.println("\n1.Add Product");
                System.out.println("2.Add Customer");
                System.out.println("3.Total Products");
                System.out.println("4.Total Customers");
                System.out.println("5.Customers By Product");
                System.out.println("6.Exit");

                System.out.print("Choice: ");
                int ch=sc.nextInt();
                sc.nextLine();

                switch(ch){
                    case 1:
                        System.out.print("Name: ");
                        String pn=sc.nextLine();
                        System.out.print("Price: ");
                        double pr=sc.nextDouble();
                        System.out.print("Stock: ");
                        int st=sc.nextInt();
                        addProduct(pn,pr,st);
                        break;

                    case 2:
                        System.out.print("Name: ");
                        String cn=sc.nextLine();
                        System.out.print("Email: ");
                        String em=sc.nextLine();
                        System.out.print("Phone: ");
                        String ph=sc.nextLine();
                        System.out.print("Product Ordered: ");
                        String po=sc.nextLine();
                        addCustomer(cn,em,ph,po);
                        break;

                    case 3:
                        totalProducts();
                        break;

                    case 4:
                        totalCustomers();
                        break;

                    case 5:
                        System.out.print("Product Name: ");
                        String p=sc.nextLine();
                        customersByProduct(p);
                        break;

                    case 6:
                        System.exit(0);
                }
            }catch(Exception e){
                System.out.println(e);
            }
        }
    }
}