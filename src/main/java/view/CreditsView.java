package main.java.view;

import java.awt.Toolkit;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import main.java.model.FileScoreboard;

public class CreditsView implements Displayable {
	private static double width = Toolkit.getDefaultToolkit().getScreenSize().getWidth()/4;
	private static double height = Toolkit.getDefaultToolkit().getScreenSize().getHeight()/1.50;	

	private Scene scene;
	private VBox layout;
	
	/**
	 * Class constructor
	 */
	
	CreditsView(Stage stage){
		layout = new VBox();
		Label title = new Label("Credits");
		title.getStyleClass().addAll("sub-title-label");
		Label msg = new Label("This nice and working game\nis brought you by:"
				+ "\nOrazi Filippo"
				+ "\nSambuchi Luca"
				+ "\nNardini Filippo"
				+ "\n\nhere's a nice picture");
		layout.getChildren().addAll(title,msg);
		msg.getStyleClass().add("-fx-font-size: 10");
		FileInputStream input;
		try {
			input = new FileInputStream("src/main/resources/image/eg.PNG");
			final ImageView imv = new ImageView();
	        final Image image2 = new Image(input);
	        imv.setImage(image2);
	        imv.setPreserveRatio(true);
	        imv.setFitHeight(height/5);
	        layout.getChildren().add(imv);

		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("immage not found");
		}
		Button exit = new Button("Exit");
		exit.setOnAction(e -> {
			stage.close();
		});
		
		layout.getChildren().addAll(exit);
		layout.setSpacing(height/20);
		layout.setAlignment(Pos.TOP_CENTER);
		layout.setPadding(new Insets(height/10,0 ,height/10,0 ));
		scene = new Scene(layout, width, height);
		scene.getStylesheets().add("style.css");
	}

	@Override
	public Scene getScene() {
		// TODO Auto-generated method stub
		return this.scene;
		}

}
