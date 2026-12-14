public class Seat{
	private int seatNumber;
	private boolean reserved;
	
	public Seat(int seatNumber){
		this.seatNumber=seatNumber;
	}
	public boolean isReserved(){
		if (reserved==true)
		{
			return true;
		}
		else
		{
			return false;
		}
		
	} 
	public boolean reserve(){
		if (reserved==true)
		{
			System.out.println("Seat is reserved");
			return false;
		}
		else
		{
			System.out.println("Seat reserved successfully" );
			reserved=true;
			return true;
		}
	}
	public int getSeatNumber(){
		return seatNumber;
	}
}