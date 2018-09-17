package main.java.view;

import java.awt.Toolkit;

import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PauseView implements Displayable{
	private static double width = Toolkit.getDefaultToolkit().getScreenSize().getWidth()/1.5;
	private static double height = Toolkit.getDefaultToolkit().getScreenSize().getHeight()/1.25;	
	
	public PauseView(Stage stage){
		VBox layout = new VBox();
	}
	public Scene getScene() {
		return null;
	}

}
