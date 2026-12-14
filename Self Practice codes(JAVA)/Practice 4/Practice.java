public class Practice{
	private String id;
private String name;
private static int totalStudents;
public Practice(String id, String name) {
this.id = id;
this.name = name;
totalStudents++;
}
public static int getTotalStudents() {
return totalStudents;
}
}