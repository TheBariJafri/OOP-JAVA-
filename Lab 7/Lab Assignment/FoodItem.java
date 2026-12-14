public class FoodItem{
	private int itemCode;
	private String name;
	private double price;
	private FoodCategory category;
	
	public FoodItem(int itemCode,String name,double price,FoodCategory category){
		this.itemCode=itemCode;
		this.name=name;
		this.price=price;
		this.category = category;
	}
	public FoodItem(int itemCode,String name,double price){
		this(itemCode,name,price,FoodCategory.MAIN_COURSE);
	}
	public int getCode(){
		return itemCode;	
	}
	public String getName(){
		return name;	
	}
	public double getPrice(){
		return price;	
	}
	public FoodCategory getCategory(){
		return category;	
	}
	public void displayItem(){
		System.out.println(itemCode);
		System.out.println(name);
		System.out.println(price);
		System.out.println(category);
		System.out.println("<===========||===========>");
	}
}