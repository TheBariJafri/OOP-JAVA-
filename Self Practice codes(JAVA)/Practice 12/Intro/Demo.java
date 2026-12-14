import java.util.ArrayList;
public class Demo{
	public static void main(String args[]){
			
		ArrayList<Person> campus = new ArrayList<>();		
		campus.add(new Student("Abeer", "SP26-BAI-005"));
       		campus.add(new Teacher("Dr. Bhatti", "CSC241"));
		for(int i =0;i<campus.size(); i++){
			Person p = campus.get(i);
			p.introduce();
			
			if(p instanceof Student){
				Student s = (Student) p;
				s.Study(); 
			}
		}
	}	
}