import java.util.Scanner;

    public class main {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Customer");
                System.out.println("2. Create Account");
                System.out.println("3. Deposit Money");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");
2
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        CustomerService.addCustomer();
                        break;

                    case 2:
                        AccountService.createAccount();
                        break;

                    case 3:
                        TransactionService.deposit();
                        break;

                    case 4:
                        System.out.println("Thank you 🙏 Visit Again!");
                        System.exit(0);

                    default:
                        System.out.println("❌ Invalid choice, try again");
                }
            }
        }
    }

