import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.geometry.Insets;

	public class Rental extends Application{
		private String savedName ="";
		private String savedRoll ="";
		private double dailyRate;
		private int rentalDays;
		private Stage primaryStage;

	@Override
	public void start(Stage stage){
		this.primaryStage=stage;
		primaryStage.setTitle("<====RENTAL DETAILS====>");
		showFirstStage();
		primaryStage.show();
	}	
	public void showFirstStage(){
		GridPane pane = new GridPane();
		pane.setHgap(15);
		pane.setVgap(20);
		pane.setPadding(new Insets(20));
		
		Label nameLabel = new Label("Name: ");
		TextField nameField = new TextField();
		nameField.setPromptText("Enter Name: ");
		pane.add(nameLabel,0,0);
		pane.add(nameField,1,0);
	
		Label regLabel = new Label("Registration: ");
		TextField regField = new TextField();
		regField.setPromptText("Enter Roll: ");
		pane.add(regLabel,0,1);
		pane.add(regField,1,1);
		
		Button save = new Button("Save");
		Button view = new Button("View");
		pane.add(save,1,2);
		pane.add(view,1,3);	
		Label statusLabel = new Label();
		pane.add(statusLabel,0,4);
		
		save.setOnAction( e ->{
			if(nameField.getText().isBlank()){
				statusLabel.setText("Enter Name!!!");
				return;
			}
			if(regField.getText().isBlank()){
				statusLabel.setText("Enter Roll!!!");
				return;
			}
			String name = nameField.getText();
			String roll = regField.getText();
			savedName = name;
			savedRoll = roll;
			statusLabel.setText("Saved Successfully.");		
		});
		view.setOnAction( e ->{
			showSecondaryStage();
		});
		Scene scene = new Scene(pane,400,300);
		primaryStage.setScene(scene);	
	}
	public void showSecondaryStage(){
		GridPane pane = new GridPane();	
		pane.setHgap(15);
		pane.setVgap(30);
		pane.setPadding(new Insets(30));
		
		pane.add(new Label("Name: " + savedName),0,0);
		pane.add(new Label("Roll Number: " + savedRoll),1,0);
		
		TextField equipmentField = new TextField();
        	equipmentField.setPromptText("Enter equipment");
	       	pane.add(new Label("Equipment Name: "), 0, 2);
        	pane.add(equipmentField,1, 2);
		
		Label rentdays = new Label("Number of Days: ");
		TextField days = new TextField();
		days.setPromptText("Days: ");
		pane.add(rentdays,0,3);
		pane.add(days,1,3);
		
		Label resultLabel=new Label();
		Label rate = new Label("Rate(Per day): ");
		TextField rent = new TextField();
		rent.setPromptText("Rent: ");
		pane.add(rate,0,4);
		pane.add(rent,1,4);
		pane.add(resultLabel,0,6,4,1);
		
		Button calc = new Button("Total");
		Button back = new Button("Back");
		Button clear = new Button("Clear");
		Button set = new Button("Set");
		pane.add(calc,0,5);
		pane.add(back,1,5);
		pane.add(clear,2,5);
		pane.add(set,3,5);
		set.setOnAction( e->{
			dailyRate = Double.parseDouble(rent.getText());
			rentalDays = Integer.parseInt(days.getText());
			
		});
		calc.setOnAction( e->{
			try{
				double total = dailyRate * rentalDays;
				resultLabel.setText("Total: "+total+"PKR");
			}
			catch(NumberFormatException ex){
				resultLabel.setText("Invalid rate or Number of days");
			}
		});
		clear.setOnAction( e->{
			rent.clear();
			days.clear();
			equipmentField.clear();
			
		});
		back.setOnAction( e->{
			showFirstStage();
		});


		
		Scene scene2 = new Scene(pane, 850, 580);
	       	primaryStage.setScene(scene2);
	}
		public static void main(String[] args) {
        	launch(args);
    		}
}