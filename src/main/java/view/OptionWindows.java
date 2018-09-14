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

public class OptionWindows  extends Application implements Drawable {
	private static double width = Toolkit.getDefaultToolkit().getScreenSize().getWidth();
	private static double height = Toolkit.getDefaultToolkit().getScreenSize().getHeight();	
	
	@Override
	public Pane getPane() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		primaryStage.setTitle("Tetris - Option");
		/*layout = new GridPane();
		layout.setPadding(new Insets(height/40, width/60, height/40, width/60));
		layout.setVgap(height/40);
		layout.setHgap(width/60);
		layout.setGridLinesVisible(true);
		*/

		BorderPane layout = new BorderPane();
		layout.setTop(titleZone());;
		layout.setLeft(null);
	
		layout.setCenter(musicZone());
		//layout.setRight(inputZone());
		layout.setBottom(bottomZone());
		
		Scene scene = new Scene(layout,width/1.5,height/1.25);
		scene.getStylesheets().add(this.getClass().getResource("\\OptionWindowStyle.css").toString());
		primaryStage.setScene(scene);
		primaryStage.show();
	}
	
	
	private Node titleZone() {
        FlowPane tPane = new FlowPane(Orientation.HORIZONTAL,width/40,height/30);
        tPane.setAlignment(Pos.TOP_CENTER);
		Label title = new Label("OPTIONS");
		title.getStyleClass().add("title");	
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
		cPane.getChildren().addAll(credits,back);
		return cPane;
	}	
	/*
	private Node inputZone() {
	
		return null;
	}
	*/
	private Node musicZone() {
		final double initValue = 50;
		GridPane mPane = new GridPane();
		mPane.setPadding(new Insets(height/10,width/60,height/40,width/60)); 
		mPane.setVgap(height/40);
		mPane.setHgap(width/40);
		
		Label sound= new Label("SOUND");
		sound.getStyleClass().add("sub-title-label");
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

}
