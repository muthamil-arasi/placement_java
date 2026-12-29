package encapsulation;

// encapsulation means wrapping variables and the methods in a single unit
class BankAccount{
	private double balance; //private variable
	
	public void deposite(double amount) {    // method
		if(amount>0) {
			balance=balance+amount;
			System.out.println("Amount deposited");
		}
		else {
			System.out.println("Invalid amount");
		}
	}
	
	public void withdraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance-=amount;
			System.out.println("Withdraw Successfully");
		}
		else {
			System.out.println("Insuffecient balance");
		}
	}
	
	public double getbalance() {   // inbuild function
		return balance;
	}
	
	
	// get --> method returns the variable value
	// set --> method it will set the values
}
public class Encapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BankAccount b=new BankAccount();
		b.deposite(5000);
		b.withdraw(2000);
		System.out.println(b.getbalance());
	}

}
