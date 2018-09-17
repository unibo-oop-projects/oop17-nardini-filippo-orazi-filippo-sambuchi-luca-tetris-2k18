package main.java.view;


import java.awt.Toolkit;
import java.text.NumberFormat;


import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;


import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;


import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;

import javafx.scene.layout.TilePane;
import javafx.stage.Stage;

<<<<<<< HEAD
import static main.java.view.Dimensions.*;
=======

import static main.java.view.Dimensions.*;
import java.text.NumberFormat;
>>>>>>> fe9f08f56df2afceb6c866392024e865c1a432ee



public class OptionWindows implements Displayable {
	private final BorderPane layout;
	private final Scene scene;
	private final Stage stage;
	
	
	public Scene getScene() {
		return scene;

	}
	
	public OptionWindows(final Stage stage) throws Exception {
		layout = new BorderPane();
		layout.setTop(titleZone());;
		layout.setLeft(null);
		layout.setCenter(musicZone());
		layout.setBottom(bottomZone());
		scene = new Scene(layout,WIDTH.getValue(),HEIGHT.getValue());
		scene.getStylesheets().add("style.css");
		this.stage=stage;
	}
	
	
	private Node titleZone() {
        FlowPane tPane = new FlowPane(Orientation.HORIZONTAL,WIDTH.getValue()/40,HEIGHT.getValue());
        tPane.setAlignment(Pos.TOP_CENTER);
		Label title = new Label("OPTIONS");
		title.getStyleClass().addAll("outline","title");	
		tPane.getChildren().add(title);
		return tPane;
	}
	
	private Node bottomZone() {
		TilePane cPane = new TilePane();
		cPane.setPadding(new Insets(0,0,HEIGHT.getValue()/30,0));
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
			stage.setScene(new MainWindows(stage).getScene());
		});
		cPane.setHgap(WIDTH.getValue()/5);
		cPane.getChildren().addAll(credits,back);
		return cPane;
	}	

	
	private Node musicZone() {
		final double initValue = 50;
		GridPane mPane = new GridPane();
		mPane.setPadding(new Insets(HEIGHT.getValue()/10,HEIGHT.getValue()/60,HEIGHT.getValue()/40,HEIGHT.getValue()/60)); 
		mPane.setVgap(HEIGHT.getValue()/40);
		mPane.setHgap(HEIGHT.getValue()/40);
		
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





}
