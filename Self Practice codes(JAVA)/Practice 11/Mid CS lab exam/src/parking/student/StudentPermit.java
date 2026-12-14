package parking.student;
import parking.core.*;

class StudentPermit extends ParkingPermit{
	protected String department;
	public StudentPermit(String department,String plateNo,ParkingZone zone,int d, int m,int y){
		super(plateNo,zone,d,m,y);
		this.department=department;
	}
	public int studentFee(){
		return 600;
	}
	public void printStudent(){
		super.printBasic();
		System.out.println("Department: "+ department);
	}
}
package parking.student;
import parking.core.*;

class ReservedStudentPermit extends ParkingPermit{
	private int slotNo;	
	public 	ReservedStudentPermit(int slotNo,String platNo,ParkingZone zone, int d, int m , int y){
	
	private String reservedSpotNo;;

}