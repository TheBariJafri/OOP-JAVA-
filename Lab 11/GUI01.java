

 

public class GUI01 extends Application{
	private String savedName = "";
	private String savedReg = "";
	private String savedSubject = "";
	private String savedEmail = "";
	private Stage primaryStage ;
	private String savedMarks = "";

	@Override
	public void start(Stage stage){
		this.primaryStage = stage;
		primaryStage.show();
		showFirstPage();
		primaryStage.setTitle("<========MARKS========>");
		
	}
	private void showFirstPage(){
		GridPane pane = new GridPane();
	
		pane.setHgap(30);
		pane.setVgap(30);
		pane.setPadding(new Insets(40));
	
		Label nameLabel = new Label("Name: ");
		TextField nameField = new TextField();
		nameField.setPromptText("Enter name ");
		pane.add(nameLabel,0,0);
		pane.add(nameField,1,0);
		
		Label regLabel = new Label("Roll No: ");
		TextField regField = new TextField();
		regField.setPromptText("Enter roll NO: ");
		pane.add(regLabel,0,1);
		pane.add(regField,1,1);
		
		Label subjectLabel = new Label("Subject Name: ");
		TextField subjectField = new TextField();
		subjectField.setPromptText("Enter Subject name: ");
		pane.add(subjectLabel,0,2);
		pane.add(subjectField,1,2);
	
		Label marksLabel = new Label("Marks Obtained: ");
		TextField marksField = new TextField();
		marksField.setPromptText("Enter Marks: ");
		pane.add(redgLabel,0,3);
		pane.add(redgField,1,3);
	
		Button save = new Button("Save");	
		pane.add(save,1,4);
		saved.setOnAction(e ->{
			savedName = nameField.getText
			
		})
	}		
}