public class CartItem{
	private Product product
	private int quantity;
	
	public CartItem(Product product,int quantity){
		this.product=product;
		this.quantity=quantity;
	}
	public double getSubTotal(){		
		double subtotal=quantity*product.getPrice();
		return subtotal
	}
	public void displayCartItem(){
		System.out.println("Product name: " + product.getName());
		System.out.println("Quantity: " + quantity);		
	}
}