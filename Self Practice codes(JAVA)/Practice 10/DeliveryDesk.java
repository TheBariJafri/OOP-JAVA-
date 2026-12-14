public class DeliveryDesk{
	private String deskName;
	private int ordercount;
	private int ridercount;
	private FoodOrder[] orders= new FoodOrder[3];
	private DeliveryRider [] riders = new DeliveryRider[2];
	
	public DeliveryDesk(String deskName){
		this.deskName=deskName;
	}
	public void addOrder(FoodOrder order){
		if(ordercount==orders.length)
		{
			System.out.println("Full");
		}
		
		else{
			orders[ordercount]=order;
			ordercount++;
		}
	}
	public void addRider(DeliveryRider rider){
		if(ridercount==riders.length)
		{
			System.out.println("Busy");
		}
		
		else{
			riders[ridercount]=rider;
			ridercount++;
		}
	}

}