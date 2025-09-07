import java.util.ArrayList;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class JavaMinesweeper extends Application {
	@Override // Override the start method in the Application class
	public void start(Stage primaryStage) {
		// Create the START and SHOW buttons and the score label.
	    Button btStart = new Button("START");
	    Button btShow = new Button("SHOW");
	    Label score = new Label("00");
	    
	    // Create the ArrayList to store the buttons in the GridPane.
	    ArrayList<Button> mineButtons = new ArrayList<Button>();
	    
	    // Create and initialize variables for the size of the grid.
	    int cols = 8;
	    int rows = 8;
	    int totalbuttons = cols * rows;
	    
	    // Create the buttons and add to the ArrayList.
	    for(int i = 0; i < totalbuttons;i++) {
	        Button btvisual = new Button(" ");
	        mineButtons.add(btvisual);
	    }
	    
	    // Create the GridPane that will store the buttons.
	    GridPane pane = new GridPane();
	    pane.setAlignment(Pos.CENTER);
	    pane.setPadding(new Insets(10, 10, 10, 10));
	    pane.setHgap(0.0);
	    pane.setVgap(0.0);
	    
	    // Create and initialize a counter to track which button is being inserted into the GridPane.
	    int count = 0;
	    
	    // Insert buttons to be displayed in the GridPane based on how many rows and columns were initialized before.
	    for(int i = 0; i < rows; i++) {
	    	for(int j = 0;j < cols; j++) { 
	    		pane.add(mineButtons.get(count),j,i);
	    		count++;
	    	}
	    }
	    
	    // Create an HBox to display the START and SHOW buttons and the score label.
	    HBox hbox = new HBox(15);
	    hbox.setAlignment(Pos.CENTER);
	    hbox.setPadding(new Insets(10,0,0,0));
	    hbox.getChildren().add(btStart);
	    hbox.getChildren().add(score);
	    hbox.getChildren().add(btShow);
	    
	    // Create a BorderPane to display the HBox on top and the GridPane in the center.
	    BorderPane bpane = new BorderPane(); 
	    bpane.setTop(hbox);
	    bpane.setCenter(pane);
	    
	    // Create a scene using the BorderPane object.
	    Scene scene = new Scene(bpane);
	    primaryStage.setTitle("Minesweeper (Java Edition)"); // Set the stage title.
	    primaryStage.setScene(scene); // Place the scene in the stage.
	    primaryStage.show(); // Display the stage.
	}
	  
	/**
	* The main method is only needed for the IDE with limited
	* JavaFX support. Not needed for running from the command line.
	*/
	public static void main(String[] args) { 
		launch(args);
	}	
}