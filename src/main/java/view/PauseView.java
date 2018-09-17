package main.java.view;

import java.awt.Toolkit;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PauseView implements Displayable{
	private static double width = Toolkit.getDefaultToolkit().getScreenSize().getWidth()/1.5;
	private static double height = Toolkit.getDefaultToolkit().getScreenSize().getHeight()/1.25;	
	
	public PauseView(Stage stage){
		VBox layout = new VBox();
		layout.setSpacing(height/4);
		Button exit = new Button("Exit Game");
		exit.setOnAction(e -> {
			Displayable mainMenu = new MainWindow();		
			stage.setScene(mainMenu.getScene());
		});
		
		Button resume = new Button("Resume Game");
	/*	resume.setOnAction(e -> {
		}
*/	}
	public Scene getScene() {
		return null;
	}

}
