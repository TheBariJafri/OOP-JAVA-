public class Product{
	private static int nextId=1;
	private static final String ID_SUFFIX="-PRD";
	private final String id;
	private String name;
	private double price;
	private Date manufacturingDate; 
	
	public Product(String name,double price,Date manufacturingDate){
		this.name=name;
		this.price=price;
		this.manufacturingDate=new Date(manufacturingDate);
		this.id=nextId+ ID_SUFFIX;
		nextId++;
	}
	public double getPrice(){
		return price;
	}
	public String getId(){
		return id;
	}
	public void displayDetails(){
		System.out.println("Product ID: "+ id);
		System.out.println("Product name: "+ name);
		System.out.println("Price: $"+ price);
		System.out.println("Manufacturing Date: ");
		manufacturingDate.displayDate();
		
					
	}

}
	class ClothingProduct extends Product{
	private String size;
	public ClothingProduct(String name,double price, Date manufacturingDate, String size){
		super(name,price,manufacturingDate);
		this.size=size;
	}
	@Override
	public void displayDetails(){
		super.displayDetails();
		System.out.println("Size(S,M,L,XL,XXL): "+ size);
		System.out.println("<==============||==============>");
	}

}