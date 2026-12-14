public class Person{
	private String personId;
	private String name;
	
	public Person(){}
	public Person( String personId,String name){
		this.personId=personId;
		this.name=name;
	}
	public void displayInfo(){
		System.out.println("Person ID: " + personId);
		System.out.println("Name: " + name);
	}
}
class Customer extends Person{
	private String address;
	public Customer(String personId,String name,String address)
	{
		super(personId,name);
		this.address=address;	
	}
	@Override
	public void displayInfo(){
		super.displayInfo();
		System.out.println("Delivery Address: " + address);
	}
} 
class DeliveryRider extends Person{
	private String vehicleNumber;
	public DeliveryRider(String personId,String name,String vehicleNumber){
		super(personId,name);
		this.vehicleNumber=vehicleNumber;
	}
	@Override
	public void displayInfo(){
		super.displayInfo();
		System.out.println("Vehicle Number: " + vehicleNumber);
	}
}	