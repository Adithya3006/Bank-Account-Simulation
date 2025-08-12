public class  Main{
    public static void main(String[] args) {
        // Create accounts
        Account account1 = new Account("1001", "John Doe", 1000.00);
        Account account2 = new Account("1002", "Jane Smith", 500.00);
        
        System.out.println("\n Initial balances For Users");
        System.out.println("-----------------------------");
        account1.printBalance();
        account2.printBalance();

        System.out.println("\nPerforming transactions...");
        System.out.println("-----------------------------");
        account1.deposit(200.50);
        account1.withdraw(100.25);
        account2.deposit(300.00);
        account1.transfer(account2, 250.75);
        account2.withdraw(100.00);
        
        
        System.out.println("\nAttempting invalid operations...");
        System.out.println("-----------------------------");
        account1.withdraw(2000.00);  // Insufficient funds
        account1.deposit(-100.00);   // Negative deposit
        account1.transfer(account2, -50.00); // Negative transfer

        // Print transaction histories
        account1.printTransactionHistory();
        account2.printTransactionHistory();
    }
}
