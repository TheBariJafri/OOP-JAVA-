public class Date{
	private int day;
	private int month;
	private int year;
	
	public Date(int day,int month,int year){
		this.day=day;
		this.month=month;
		this.year=year;
	}
	public Date(Date other){
		this (other.day,other.month,other.year);
	}
	public void displayDate(){
		System.out.printf("The date is: %02d/%02d/%04d%n", day, month, year); 
	}	
}