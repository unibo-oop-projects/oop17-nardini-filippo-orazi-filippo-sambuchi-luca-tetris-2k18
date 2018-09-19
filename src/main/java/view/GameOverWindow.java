package main.java.view;

import static main.java.view.Dimensions.HEIGHT;
import static main.java.view.Dimensions.WIDTH;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class GameOverWindow implements Displayable {
	private Scene scene;
	private VBox layout;
	private Stage stage;
	
	public GameOverWindow (Stage stage) {
		layout = new VBox();
		this.stage = stage;
		layout.setAlignment(Pos.TOP_CENTER);
		Label title = new Label("GAME OVER");
		title.getStyleClass().addAll("title","newhighscore");


		Label sorry = new Label("I'm really sorry\nyou seemed good at this game");
		sorry.getStyleClass().add("sub-title-label");
		sorry.setStyle("-fx-font-size: 25");
		sorry.setAlignment(Pos.CENTER);
		
		Button back = new Button("back");
		back.setOnAction(e -> {
			stage.setScene(new MainWindows(stage).getScene());
		});
		
		Button high = new Button("High Score");
		high.setOnAction(e -> {
			Stage scoreBoard = new Stage();
			scoreBoard.setTitle("Score board");
			ScoreboardWindow scoreB= new ScoreboardWindow(scoreBoard);	
			scoreBoard.setScene(scoreB.getScene());
			scoreBoard.show();		
		});
		
		layout.setSpacing(HEIGHT.getValue()/20);
		layout.getChildren().addAll(title,sorry,high,back);
		layout.setPadding(new Insets(HEIGHT.getValue()/25,0 ,HEIGHT.getValue() /3,0 ));
		scene = new Scene(layout, WIDTH.getValue(), HEIGHT.getValue());
		scene.getStylesheets().add("style.css");
	}
		
	/*}
	private Pane topPane() {
		VBox tPane = new VBox();
		
		tPane.getChildren().addAll(title,sorry);
		tPane.setAlignment(Pos.CENTER);
		return tPane;
	}
	
	private Pane botPane() {
		bPane.getChildren().addAll(back);
		bPane.setAlignment(Pos.TOP_CENTER);
		bPane.setPadding(new Insets(0,0,HEIGHT.getValue() /3,0));
		return bPane;
	}
	
	private Pane centerPane() {
		ScoreboardWindow board = new ScoreboardWindow(stage);
		Pane cPane = board.getLayout();
		cPane.getStylesheets().add("-fx-background-color: black");
		cPane.setPadding(new Insets(0,WIDTH.getValue()/3,0,WIDTH.getValue()/3));;
		return cPane;
	}*/
	public Scene getScene() {
		return scene;
	}

}
