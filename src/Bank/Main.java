package Bank;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter Account Holder Name:-");
		String name = s.nextLine();
		
		System.out.println("Enter Initial Balance:-");
		double balance = s.nextDouble();
		
		Account a = new Account(name, balance);
		
		while(true)
		{
			 System.out.println("---🏦🏦Bank Menu 🏦🏦---");
			 System.out.println("1. Deposit");
	         System.out.println("2. Withdraw");
	         System.out.println("3. Check Balance");
	         System.out.println("4. Transaction History");
	         System.out.println("5. Exit");
	         System.out.print("Enter your choice: ");
	         int choice = s.nextInt();
	         
	         switch(choice)
	         {
	         case 1 :
	        	 System.out.println("Enter amount to deposit..");
	        	 a.deposit(s.nextDouble());
	        	 break;
	        	 
	         case 2 :
	        	 System.out.println("Enter amount to withdraw..");
	        	 a.withdraw(s.nextDouble());
	        	 break;
	        
	         case 3:
	        	 a.displayBalance();
	        	 break;
	        	 
	         case 4 :
	        	 a.showTransactionHistory();
	        	 break;
	        	 
	         case 5 :
	        	 System.out.println("Thank you for using the Bank Simulation !...");
	        	 
	        	 
	        default :
	        	System.out.println("invalid Choice...");
	         }
		}
	}

}
