// Main class that runs the banking application
public class BankingSystem {

	// Entry point of the program
	public static void main(String[] args) {

		// Create a savings account with initial balance and interest rate
		SavingsAccount savingsAccount = new SavingsAccount("SA76566", "Joe Brown", 1000.0, 3.5);

		// Create a checking account with initial balance and overdraft limit
		CheckingAccount checkingAccount = new CheckingAccount("CA74434", "William Smith", 500.0, 200.0);

		// Display initial savings account information
		savingsAccount.displayAccountInfo();
		System.out.println();

		// Perform deposit and withdrawal operations on savings account
		savingsAccount.deposit(250.0);
		savingsAccount.withdraw(60.0);
		System.out.println();

		// Display updated savings account information
		savingsAccount.displayAccountInfo();
		System.out.println();

		// Display initial checking account information
		checkingAccount.displayAccountInfo();
		System.out.println();

		// Perform deposit and withdrawal operations on checking account
		checkingAccount.deposit(400.0);
		checkingAccount.withdraw(750.0);
		System.out.println();

		// Display updated checking account information
		checkingAccount.displayAccountInfo();
	}
}
