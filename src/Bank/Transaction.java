package Bank;

public class Transaction {
	private String type;
	private double amount;
	private double balanceAfter;
	private String date;
	public Transaction(String type, double amount, double balanceAfter) {
		super();
		this.type = type;
		this.amount = amount;
		this.balanceAfter = balanceAfter;
		this.date = date;
	}
	@Override
	public String toString() {
		return "Transaction [type=" + type + ", amount=" + amount + ", balanceAfter=" + balanceAfter + ", date=" + date
				+ "]";
	}
	
	
	

}
