import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.geometry.Insets;
import javafx.scene.control.Button;

public class Details extends Application{
	private String savedName = "";
	private String savedRoll = "";
	private double dailyRate;
	private int rentalDays;
	private Stage primaryStage;
	@Override
	public void start(Stage stage){
		this.primaryStage = stage;
		primaryStage.show();
		showFirstPage();
		primaryStage.setTitle("<=====Student Details=====>");
	}
	private void showFirstPage(){
		GridPane pane =new GridPane();
		pane.setHgap(20);
		pane.setVgap(20);
		pane.setPadding(new Insets(20));

		Label nameLabel = new Label("Name: "); 
		TextField nameField = new TextField();
		nameField.setPromptText("Enter name ");
		pane.add(nameLabel,0,0);
		pane.add(nameField,1,0); 
	
		Label regLabel = new Label("Registration: "); 
		TextField regField = new TextField();
		regField.setPromptText("Enter Registration Number: ");
		pane.add(regLabel,0,1);
		pane.add(regField,1,1); 
	
		Button save = new Button("Save: ");
		pane.add(save,1,2);
	
		save.setOnAction(e ->{
		if(nameField.getText().isEmpty())
		{
			System.out.Println("Enter name:");
			return;
		}
		if(regfield.getText().isEmpty())
		{
			System.out.Println("Enter Registration:");
			return;
		}

		String name = nameField.getText();
		String roll = regField.getText();
		
		savedName = name;
		savedRoll = roll;
	
		showSecondPage();
		
		});
			
		primaryStage.setScene(new Scene(pane,400,400));
		
	}
	
	
	private void showSecondPage(){
		GridPane pane = new GridPane();
		pane.setHgap(20);
		pane.setVgap(20);
		pane.setPadding(new Insets(20));
	
		pane.add(new Label("Name: " + savedName),0,1);
		pane.add(new Label("Registration No: " + savedRoll),0,2);
		
	TextField equipmentField = new TextField();
	TextField rateField = new TextField();
	TextField daysField = new TextField();
	equipmentField.setPromptText("Enter equipment");
	rateField.setPromptText("Enter rate");
	daysField.setPromptText("Enter days");
	
	pane.add(new Label("Equipment Name: "),0,2);
	pane.add(equipmentField,1,2);
	pane.add(new Label("Daily rate: "),0,3);
	pane.add(rateField,1,3);
	pane.add(new Label("Days rented: "),0,4);
	pane.add(daysField,1,4);
	
	Label display = new Label();
	pane.add(display,3,3);
	
	Button calc = new Button("Calculate Rental: ");
	Button back = new Button("Back");
	Button clear = new Button("Clear");
	Button exit = new Button("Exit"); 
	pane.add(calculate,0,4);
	pane.add(back,1,5);
	pane.add(clear,0,7);
	pane.add(exit,1,7);
		
	calc.setOnAction( e ->{
		display.setText("");
		if(equipmentfield.getText().isEmpty())
		{
			System.out.println("Enter equipment name ");
			return;
		}
		String equipment = equipmentField.getText();
		
	});
	back.setOnAction( e -> ShowFirstPage());
	exit.setOnAction( e -> primaryStage.close());
	
	
}




	

