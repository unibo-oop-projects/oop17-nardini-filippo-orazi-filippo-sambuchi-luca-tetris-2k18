package main.java.view;
import javafx.application.Application;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.TilePane;
import javafx.stage.Stage;
import java.awt.Toolkit;

import static main.java.view.Dimensions.*;
import javafx.scene.Node;

public class MainWindows implements Displayable {
	/*private static double width = Toolkit.getDefaultToolkit().getScreenSize().getWidth()/1.5;
	private static double height = Toolkit.getDefaultToolkit().getScreenSize().getHeight()/1.25;*/	
	private final BorderPane layout;
	private Stage stage;
	private Scene scene;
	
	public MainWindows(Stage stage) {
		this.stage = stage;
		layout = new BorderPane();
		layout.setTop(titleZone());;
		layout.setLeft(null);
	
		layout.setCenter(centerZone());
		//layout.setRight(inputZone());
		layout.setBottom(null);
		scene = new Scene(layout,WIDTH.getValue(),HEIGHT.getValue());
		scene.getStylesheets().add("style.css");
	}
	

	public Node centerZone() {

		TilePane cPane = new TilePane();
		cPane.setOrientation(Orientation.VERTICAL);
		cPane.setAlignment(Pos.CENTER);
		cPane.setVgap(25);
		
		Button singlePlayer = new Button("SINGLE PLAYER");
		Button highscore = new Button("HIGHSCORE");
		Button options = new Button("OPTIONS");
		Button exit = new Button("EXIT");
		
		highscore.setOnAction(e -> {
			 Stage scoreBoard = new Stage();
			 scoreBoard.setTitle("Score board");
			 ScoreboardWindow scoreB= new ScoreboardWindow(scoreBoard);	
			 scoreBoard.setScene(scoreB.getScene());
			 scoreBoard.show();
		});
		
		options.setOnAction(e -> {
			try {
				stage.setScene(new OptionWindows(stage).getScene());
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}) ;
		
		exit.setOnAction(e -> {
			System.exit(1);
		});
		
		singlePlayer.getStyleClass().add("buttonsMenu");
		highscore.getStyleClass().add("buttonsMenu");
		options.getStyleClass().add("buttonsMenu");
		exit.getStyleClass().add("buttonsMenu");
		
		
		
		cPane.getChildren().addAll(singlePlayer , highscore , options , exit);
		
		return cPane;
	}
	
	
	public Node titleZone() {
		    FlowPane tPane = new FlowPane(Orientation.HORIZONTAL,WIDTH.getValue()/40,HEIGHT.getValue()/30);
	        tPane.setAlignment(Pos.TOP_CENTER);
			Label title = new Label("TETRIS");
			title.getStyleClass().add("mainTitle");	
			tPane.getChildren().add(title);
			return tPane;
	}

	@Override
	public Scene getScene() {
		// TODO Auto-generated method stub
		return scene;
	}
	

}
