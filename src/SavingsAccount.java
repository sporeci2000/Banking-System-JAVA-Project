// SavingsAccount is a specific type of BankAccount
// It adds interest rate behavior
public class SavingsAccount extends BankAccount {

	// Interest rate specific to savings accounts
	private double interestRate;

	// Constructor to initialize savings account details
	public SavingsAccount(String accountNumber, String accountHolder, double balance, double interestRate) {
		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;
		this.balance = balance;
		this.interestRate = interestRate;
	}

	// Returns the interest rate
	public double getInterestRate() {
		return interestRate;
	}

	// Updates the interest rate
	public void setInterestRate(double interestRate) {
		this.interestRate = interestRate;
	}

	// Adds money to the savings account balance
	@Override
	public void deposit(double amount) {
		balance += amount;
		System.out.println("Deposited $" + amount + " into Savings Account.");
	}

	// Withdraws money if sufficient balance is available
	@Override
	public void withdraw(double amount) {
		if (balance >= amount) {
			balance -= amount;
			System.out.println("Withdrawn $" + amount + " from Savings Account.");
		} else {
			System.out.println("Insufficient balance for withdrawal.");
		}
	}

	// Displays all savings account information
	@Override
	public void displayAccountInfo() {
		System.out.println("Savings Account Info:");
		System.out.println("Account Number: " + accountNumber);
		System.out.println("Account Holder: " + accountHolder);
		System.out.println("Balance: $" + balance);
		System.out.println("Interest Rate: " + interestRate + "%");
	}
}
