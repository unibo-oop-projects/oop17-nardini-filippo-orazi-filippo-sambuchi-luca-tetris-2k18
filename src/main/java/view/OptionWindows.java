package main.java.view;


import static main.java.view.Dimensions.HEIGHT;
import static main.java.view.Dimensions.WIDTH;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.text.NumberFormat;

import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.TilePane;
import javafx.stage.Stage;

/**
 * class that creates the option windows
 */
public class OptionWindows implements Displayable {
	private final BorderPane layout;
	private final Scene scene;
	private final Stage stage;
	private static double sliderInitValue;
	
	/**
	 * Class constructor
	 * builds the view
	 * @param stage
	 */	
	public OptionWindows(final Stage stage) throws Exception {
		layout = new BorderPane();
		layout.setTop(titleZone());;
		layout.setLeft(null);
		layout.setCenter(musicZone());
		layout.setRight(commandZone());
		layout.setBottom(bottomZone());
		scene = new Scene(layout,WIDTH.getValue(),HEIGHT.getValue());
		scene.getStylesheets().add("style.css");
		this.stage=stage;
		sliderInitValue = 2 ;//soundManager.getVolume(); 
	}
	
	/**
	 * builds the title layout
	 * 
	 * @return the title layout
	 */
	private Node titleZone() {
        FlowPane tPane = new FlowPane(Orientation.HORIZONTAL,WIDTH.getValue()/40,HEIGHT.getValue());
        tPane.setAlignment(Pos.TOP_CENTER);
		Label title = new Label("OPTIONS");
		title.getStyleClass().addAll("outline","title");	
		tPane.getChildren().add(title);
		return tPane;
	}
	
	/**
	 * builds the commands zone layout
	 * 
	 * @return the commands zone layout
	 */
	private Node commandZone() {
		FlowPane rPane = new FlowPane(Orientation.HORIZONTAL);
		rPane.setAlignment(Pos.CENTER);
		FileInputStream input;
		try {
			
			input = new FileInputStream("src/main/resources/image/comandi.png");
			final ImageView imv = new ImageView();
	        final Image image2 = new Image(input);
	        imv.setImage(image2);
	        imv.setPreserveRatio(true);
	        imv.setFitHeight(HEIGHT.getValue()/2);
	        rPane.getChildren().add(imv);
	        
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("immage not found");
		}
	
        
        return rPane;
	}
	
	/**
	 *  builds the bottom layout
	 * @return the bottom layout
	 */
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

	/**
	 * builds the music controls layout
	 * @return the music controls layout
	 */
	private Node musicZone() {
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
		audio.setValue(sliderInitValue);
		GridPane.setConstraints(audio, 1, 1);
		audio.valueProperty().addListener((obs, oldval, newVal) -> audio.setValue(newVal.intValue()));
	
		Label audioLabel = new Label();
		audioLabel.textProperty().bindBidirectional(audio.valueProperty(), NumberFormat.getNumberInstance());
		GridPane.setConstraints(audioLabel, 2, 1);

	/*	Label music= new Label("Music");
		GridPane.setConstraints(music, 0, 2);
		
		Slider musicSlide = new Slider();
		musicSlide.setValue(sliderInitValue);
		musicSlide.setMax(4);
		GridPane.setConstraints(musicSlide, 1, 2);
		musicSlide.valueProperty().addListener((obs, oldval, newVal) -> musicSlide.setValue(newVal.intValue()));
	//	musicSlide.setLabelFormatter(converter());
	//	musicSlide.setShowTickLabels(true);
	*/	
		Button apply = new Button("Apply");
		apply.setOnAction(e -> {
	//		soundManager.setVolume(audio.getValue()/100);
		});
		GridPane.setConstraints(apply, 1, 3);
		apply.setOnAction(e -> {
			
		});
		
		mPane.getChildren().addAll(sound,audio,soundEffect,audioLabel,apply);
		
		return mPane;
	}
	

	public Scene getScene() {
		return scene;

	}

/*	private StringConverter<Double> converter(){
		return new StringConverter<Double>() {
TODO        
			@Override
	        public String toString(Double n) {
	            if (n < 0.5) return "mute";
	            if (n < 1.5) return "low";
	            if (n < 2.5) return "middle";
	
	            return "max";
	        }
	
	        @Override
	        public Double fromString(String s) {
	            switch (s) {
	                case "mute":
	                    return 0d;
	                case "low":
	                    return 1d;
	                case "middle":
	                    return 2d;
	                case "expert":
	                    return 3d;
	                default:
	                    return 3d;
	            }
	        }
		};
	}*/



}
