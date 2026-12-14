package parking.app;
import parking.core.*;
public class Demo{
	
	public static void main(String args[]){
	IssueDate d = new IssueDate(1,1,21);
	System.out.println(d.format());
	ParkingZone zone = new ParkingZone("Block A", 1);
	ParkingPermit p = new ParkingPermit("lEA 123",zone,1,1,24);
	p.printBasic();

	}	
}