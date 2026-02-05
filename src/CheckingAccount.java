// CheckingAccount is another type of BankAccount
// It supports overdraft functionality
public class CheckingAccount extends BankAccount {

	// Maximum amount that can be overdrawn
	private double overdraftLimit;

	// Constructor to initialize checking account details
	public CheckingAccount(String accountNumber, String accountHolder, double balance, double overdraftLimit) {
		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;
		this.balance = balance;
		this.overdraftLimit = overdraftLimit;
	}

	// Returns the overdraft limit
	public double getOverdraftLimit() {
		return overdraftLimit;
	}

	// Updates the overdraft limit
	public void setOverdraftLimit(double overdraftLimit) {
		this.overdraftLimit = overdraftLimit;
	}

	// Adds money to the checking account balance
	@Override
	public void deposit(double amount) {
		balance += amount;
		System.out.println("Deposited $" + amount + " into Checking Account.");
	}

	// Allows withdrawal using balance + overdraft limit
	@Override
	public void withdraw(double amount) {
		if (balance + overdraftLimit >= amount) {
			balance -= amount;
			System.out.println("Withdrawn $" + amount + " from Checking Account.");
		} else {
			System.out.println("Insufficient balance for withdrawal.");
		}
	}

	// Displays all checking account information
	@Override
	public void displayAccountInfo() {
		System.out.println("Checking Account Info:");
		System.out.println("Account Number: " + accountNumber);
		System.out.println("Account Holder: " + accountHolder);
		System.out.println("Balance: $" + balance);
		System.out.println("Overdraft Limit: $" + overdraftLimit);
	}
}
