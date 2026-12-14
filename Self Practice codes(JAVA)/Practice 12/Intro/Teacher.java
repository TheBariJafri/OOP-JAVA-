public class Teacher extends Person {
	private String subject;

    	public Teacher(String name, String subject) {
        	super(name);
        	this.subject = subject;
    	}

    	@Override
    	public void introduce() {
        	System.out.println("Teacher: " + getName() + " teaches " + subject);
    	}
    	public void gradeExam() {
        	System.out.println(getName() + " is grading exams.");
    	}
}