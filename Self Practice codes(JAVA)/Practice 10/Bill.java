public class Bill{
	private String billNumber;
	private double totalAmount;
	public Bill(String billNumber,double totalAmount){
		this.billNumber=billNumber;
		this.totalAmount=totalAmount;
	}
	public void displayBill(){
		System.out.println("Bill number: " + billNumber);
		System.out.println("Amount: " + totalAmount);
	}
}