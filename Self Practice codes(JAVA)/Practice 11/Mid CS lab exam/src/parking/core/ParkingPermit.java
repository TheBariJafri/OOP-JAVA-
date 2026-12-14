package parking.core;
public class ParkingPermit{
	private static int nextId = 500;
	private int permitId;
	private String plateNo;
	private ParkingZone zone;
	private IssueDate issueDate;
	private static int IssuedCount=0;
	
	public ParkingPermit(String plateNo,ParkingZone zone, int d,int m ,int y){
		this.permitId=nextId++;
		this.plateNo=plateNo;
		this.zone=zone;
		this.issueDate=new IssueDate(d,m,y);
		IssuedCount++;
	}
	public int standardFee(){
		return 1000;
	}
	public void printBasic(){
		System.out.println("ID: "+ permitId);
		System.out.println("Number plat: "+plateNo);
		System.out.println("Parking zone info: ");
		System.out.println(zone.getLabel());
		System.out.println("Issue date: "+ issueDate.format());

	}
	public static int getIssuedCount(){
		return IssuedCount;
	}
}