package Bank;

import java.util.ArrayList;
import java.util.List;

public class Account {
	private String accountHolder;
	private double balance;
	private List<Transaction> tr;
	
	public Account(String accountHolder,double balance)
	{
		this.accountHolder=accountHolder;
		this.balance=balance;
		this.tr= new ArrayList<>();
		
	}

	public void deposit(double amount)
	{
		if(amount > 0)
		{
			balance = balance + amount;
			tr.add(new Transaction("Deposit",amount,balance));
			System.out.println("Deposited"+amount);
			
		}else {
			System.out.println("Not Deposited Yet!!!");
		}
	}
	
	////////////////////////////////////////////////
	public void withdraw(double amount)
	{
		if(amount > 0 && amount <= balance)
		{
			balance = balance - amount;
			tr.add(new Transaction("Withdraw",amount,balance));
			System.out.println("Withdraw:" +amount);
			
			
		}else {
			System.out.println("Insufficient balance or Invalid Amount!!");
		}
	}
	
	//////////////////////////////////////////////////
	public void displayBalance()
	{
		System.out.println("Current Balance:" +balance);
	}
	
	//////////////////////////////////////////////////
	
	public void showTransactionHistory()
	{
		if(tr.isEmpty()) {
			System.out.println("No Transaction found....");
			
		}else {
			for(Transaction t : tr)
			{
				System.out.println(t);
			}
		}
	}
}
