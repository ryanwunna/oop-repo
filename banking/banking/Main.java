package banking;

public class Main {
    public static void main(String[] args) {

        // 1. Constructors
        BankAccount acc1 = new BankAccount("ACC001", "Amina Wanjiru", "Savings", 5000);
        BankAccount acc2 = new BankAccount();   // default constructor

        // 2. Setters on the default account
        acc2.setAccountNumber("ACC002");
        acc2.setAccountHolder("Brian Otieno");
        acc2.setAccountType("Current");

        // 3. Getters
        System.out.println("Account 1 holder: " + acc1.getAccountHolder());
        System.out.println("Account 1 balance: " + acc1.getBalance());
        System.out.println("Account 2 type: " + acc2.getAccountType());

        System.out.println("\n=== Initial details ===");
        acc1.displayAccountDetails();
        acc2.displayAccountDetails();

        // 4. Valid transactions
        System.out.println("\n=== Valid transactions ===");
        acc1.deposit(1500);
        acc1.withdraw(800);
        acc2.deposit(3000);
        acc2.withdraw(500);
        acc1.displayAccountDetails();
        acc2.displayAccountDetails();

        // 5. Invalid transactions
        System.out.println("\n=== Invalid transactions ===");
        try { acc1.deposit(-200); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }

        try { acc1.withdraw(0); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }

        try { acc2.withdraw(100000); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }

        try { acc2.setAccountHolder("   "); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }

        try { new BankAccount("", "Test User", "Savings", 100); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }

        try { new BankAccount("ACC003", "Test User", "Savings", -50); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }

        // Balances unchanged by the failed attempts
        System.out.println("\n=== Final details ===");
        acc1.displayAccountDetails();
        acc2.displayAccountDetails();
    }
}
