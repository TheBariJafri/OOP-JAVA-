import.java.util.ArrayList;
public class StoreManagement implements CRUD{
	private final ArrayList<Product> products = new ArrayList<>();
	public StoreManagement(){}
	
	@Override
	public boolean addProduct(Product product){
		return false;
	}	
}