package main.java.view;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.TilePane;
import javafx.stage.Stage;

import java.awt.Toolkit;
import java.text.NumberFormat;

<<<<<<< HEAD
public class OptionWindows implements Drawable , Displayable {
	private static double width = Toolkit.getDefaultToolkit().getScreenSize().getWidth()/1.5;
	private static double height = Toolkit.getDefaultToolkit().getScreenSize().getHeight()/1.25;	
	private final BorderPane layout;
	
	@Override
	public Pane getPane() {
		return layout;
=======
public class OptionWindows implements Displayable {
	private static double width = Toolkit.getDefaultToolkit().getScreenSize().getWidth()/1.5;
	private static double height = Toolkit.getDefaultToolkit().getScreenSize().getHeight()/1.25;	
	private final BorderPane layout;
	private Scene scene;
	private Stage stage;
	
	
	public Scene getScene() {
		return scene;
>>>>>>> 8eba02396b017f1e9d704ca64efb0c0db40d6dea
	}
	
	public OptionWindows(Stage stage) throws Exception {
		layout = new BorderPane();
		layout.setTop(titleZone());;
		layout.setLeft(null);
		layout.setCenter(musicZone());
		//layout.setRight(inputZone());
		layout.setBottom(bottomZone());
		scene = new Scene(layout,width,height);
	}
	
	
	private Node titleZone() {
        FlowPane tPane = new FlowPane(Orientation.HORIZONTAL,width/40,height/40);
        tPane.setAlignment(Pos.TOP_CENTER);
		Label title = new Label("OPTIONS");
		title.getStyleClass().addAll("outline","title");	
		tPane.getChildren().add(title);
		return tPane;
	}
	
	private Node bottomZone() {
		TilePane cPane = new TilePane();
		cPane.setPadding(new Insets(0,0,height/30,0));
		cPane.setAlignment(Pos.CENTER);
		cPane.setOrientation(Orientation.HORIZONTAL);
		Button credits = new Button("Credits");
		Button back = new Button("Back");
		credits.setOnAction(e -> {
	/*		Displayable credits = new CreditsScene(stage);
			stage.setScene(credits.getScene());
	*/		
		});
		back.setOnAction(e -> {
			Displayable mainMenu = new MainScene();
			stage.setScene(mainMenu.getScene());
		});
		cPane.setHgap(width/5);
		cPane.getChildren().addAll(credits,back);
		return cPane;
	}	

	
	private Node musicZone() {
		final double initValue = 50;
		GridPane mPane = new GridPane();
		mPane.setPadding(new Insets(height/10,width/60,height/40,width/60)); 
		mPane.setVgap(height/40);
		mPane.setHgap(width/40);
		
		Label sound= new Label("SOUND");
		sound.getStyleClass().addAll("sub-title-label","outline");
		GridPane.setConstraints(sound, 0, 0);
		
		Label soundEffect = new Label("Sound effect");
		GridPane.setConstraints(soundEffect, 0, 1);
		
		Slider audio = new Slider();
		audio.setValue(initValue);
		GridPane.setConstraints(audio, 1, 1);
		audio.valueProperty().addListener((obs, oldval, newVal) -> audio.setValue(newVal.intValue()));

		Label soundP = new Label();
		soundP.setText(String.valueOf(initValue));
		soundP.setMaxWidth(40);
		soundP.textProperty().bindBidirectional(audio.valueProperty(), NumberFormat.getNumberInstance());
		GridPane.setConstraints(soundP, 2, 1);
		//TODO
		Label music= new Label("Music");
		GridPane.setConstraints(music, 0, 2);
		
		Slider musicSlide = new Slider();
		musicSlide.setValue(initValue);
		GridPane.setConstraints(musicSlide, 1, 2);
		musicSlide.valueProperty().addListener((obs, oldval, newVal) -> musicSlide.setValue(newVal.intValue()));
		
		Label musicP = new Label();
		musicP.setText(String.valueOf(initValue));
		musicP.setMaxWidth(40);
		musicP.textProperty().bindBidirectional(musicSlide.valueProperty(), NumberFormat.getNumberInstance());
		GridPane.setConstraints(musicP, 2, 2);
		
		Button apply = new Button("Apply");
		GridPane.setConstraints(apply, 1, 3);
		/* TODO the effect of the button */
		
		mPane.getChildren().addAll(sound,audio,soundP,soundEffect,music,musicSlide,musicP,apply);
		
		return mPane;
	}




>>>>>>> 8eba02396b017f1e9d704ca64efb0c0db40d6dea

}
