// Abstract base class that represents a generic bank account
// It defines common properties and behaviors shared by all account types
public abstract class BankAccount {

	// Protected fields so subclasses can access them directly
	protected String accountNumber;
	protected String accountHolder;
	protected double balance;

	// Returns the account number
	public String getAccountNumber() {
		return accountNumber;
	}

	// Sets or updates the account number
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	// Returns the name of the account holder
	public String getAccountHolder() {
		return accountHolder;
	}

	// Sets or updates the account holder name
	public void setAccountHolder(String accountHolder) {
		this.accountHolder = accountHolder;
	}

	// Returns the current account balance
	public double getBalance() {
		return balance;
	}

	// Updates the account balance
	public void setBalance(double balance) {
		this.balance = balance;
	}

	// Abstract method to deposit money
	// Must be implemented by subclasses
	public abstract void deposit(double amount);

	// Abstract method to withdraw money
	// Rules depend on the account type
	public abstract void withdraw(double amount);

	// Abstract method to display account details
	public abstract void displayAccountInfo();
}
