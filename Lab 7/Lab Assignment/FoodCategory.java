public class FoodCategory {
	private String categoryName;
	public static final String[] CATEGORIES = {"MAIN_COURSE", "DRINK", "SNACK", "DESSERT"};
	public static final FoodCategory MAIN_COURSE = new FoodCategory(CATEGORIES[0]);
	public static final FoodCategory DRINK = new FoodCategory(CATEGORIES[1]);
	public static final FoodCategory SNACK = new FoodCategory(CATEGORIES[2]);
	public static final FoodCategory DESSERT = new FoodCategory(CATEGORIES[3]);
	
	public FoodCategory(String categoryName){
		this.categoryName=categoryName;
	}
	@Override
    		public String toString() {
        	return categoryName;
    	}
}