public class Bus{
	private String busNumber;
	private Seat[][] seats=new Seat[3][4];
	

	public Bus(String busNumber,int rows){
		this.busNumber=busNumber;
		this.seats=seats[rows][4];		
		int seatNum=1;
		for(int i=0;i<seats.length;i++)
		{
			for(int j=0;j<seats[i].length;j++)
			{
				seats[i][j]=new Seat(seatNum);
				seatNum++;
			}
		}

	}
	public Bus(){
		this("Universal Serial Bus",2);
	}
	public void displaySeats(){
		for(int i=0;i<seats.length;i++)
		{
			System.out.println("Row" + (i+1) + " : ");
			for(int j=0;j<seats[i].length;j++)
			{
				System.out.println("[ " + seats[i][j].getSeatNumber() + "]");
			}
			System.out.println("<===========||============>");
		}
	}
	public void reserveSeat(int seatNumber){
		for(int i=0;i<seats.length;i++)
		{
			for(int j=0;j<seats[i].length;j++)
			{
				if(seats[i][j].getSeatNumber==seatNumber)
				{
					if(seats[i][j].reserve())
					{
						System.out.println("Seat : "+ seatNumber+" reserved ")
					}
					else
					{
						System.out.println("Seat : "+ seatNumber+" already reserved ")
					}	
					return;
				}
			}
		}

	}
	
	public int countAvailableSeats(){
		return 
	}
}