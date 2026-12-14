public class OrderItem{
	private Fooditem item;
	private int quantity;
	
	public OrderItem(Fooditem item,int quantity){
		this.Fooditem item=Fooditem item;
		this.quantity=quantity;
	}
	public double getSubtotal(){
		double total= (quantity)(item.price);
		return total;			

	}

}