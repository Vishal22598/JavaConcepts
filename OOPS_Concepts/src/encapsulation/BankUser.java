package encapsulation;

public class BankUser {
	public static void main(String[] args) {
		Bank hdfcBank = new Bank();
		hdfcBank.setBalance(5000);
		System.out.println(hdfcBank.getBalance());
	}
}
