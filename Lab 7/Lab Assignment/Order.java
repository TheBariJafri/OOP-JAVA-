public class Order{
	private int orderNo;
	private Customer customer = new Customer(100,"Ali");
	private OrderItems[5] items=new OrderItems[5];
	private int itemCount;
	
	public Order(int orderNo,Customer customer){
		this.orderNo=orderNo;
		this.customer = customer;
	}
	public Order(int orderNo,Customer customer,int itemCount){
		this.orderNo=orderNo;
		this.customer = customer;
		this.itemCount=itemCount;
	public void addItem(FoodItem item,int itemCount){
		for(int i =0;i < OrderItems.length;i++)
		{
			if(FoodItem==null)
			{
				
			}
		}
		
	}

}