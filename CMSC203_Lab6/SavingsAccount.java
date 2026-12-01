
public class SavingsAccount extends BankAccount 
{
	//the annual interest rate
	private double rate = 2.5;
	private int savingsNumber = 0; 
	// accountNumber of SavingsAccount is DIFFERENT to that of BankAccount class
	private String accountNumber; 
	
	public SavingsAccount(String name, double amount)
	{
		super(name, amount);
		this.accountNumber = super.getAccountNumber() + "-" + this.savingsNumber;
	}
	
	//copy constructor
	public SavingsAccount (SavingsAccount oldAccount, double amount)
	{
		super(oldAccount, amount);
		this.savingsNumber = oldAccount.savingsNumber + 1; 
		this.accountNumber = super.getAccountNumber() + "-" + this.savingsNumber;
	}
	
	public void postInterest()
	{
		double monthlyRate = this.rate / 100 / 12; 
		super.setBalance(super.getBalance() * (monthlyRate + 1.00));
	}
	
	@Override
	public String getAccountNumber()
	{
		return this.accountNumber; 
	}
	
	
	
	
	
}
