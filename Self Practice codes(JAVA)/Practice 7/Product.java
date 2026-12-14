public class Product{
	private int productId;
	private String name;
	private double price;
	private String category;
	
	public Product(int productId,String name, double price){
		this(productId,name,price,"UN-CATEGORIZED");		
	}
	public Product(int productId,String name, double price,String category){
		this.productId=productId;
		this.name=name;		
		this.price=price;
		this.category=category;	
	}
	public int getProductId(){ 
		return productId; 
	}
    	public String getName(){ 
		return name; 
	}
   	public double getPrice(){ 
		return price; 
	}
    	public String getCategory(){ 
		return category; 
	}
	public void displayProduct(){
		System.out.println("ID: " + productId);
		System.out.println("Name: " + name);
		System.out.println("Price: " + price);
		System.out.println("Category: " + category);
	}

	
}