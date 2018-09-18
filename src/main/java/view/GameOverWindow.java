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
	private BorderPane layout;
	private Stage stage;
	
	public GameOverWindow (Stage stage) {
		layout = new BorderPane();
		this.stage = stage;
		layout.setPadding(new Insets(HEIGHT.getValue()/25,0 ,HEIGHT.getValue() /3,0 ));
		layout.setTop(topPane());
		layout.setBottom(botPane());
		layout.setCenter(centerPane());
		scene = new Scene(layout, WIDTH.getValue(), HEIGHT.getValue());
		scene.getStylesheets().add("style.css");
		
	}
	private Pane topPane() {
		VBox tPane = new VBox();
		Label title = new Label("GAME OVER");
		title.getStyleClass().addAll("title","newhighscore","-fx-font-size: 50");
		Label sorry = new Label("I'm really sorry\nyou seemed good at this game");
		sorry.getStyleClass().add("sub-title-label");
		sorry.setStyle("-fx-font-size: 25");
		tPane.getChildren().addAll(title,sorry);
		tPane.setAlignment(Pos.CENTER);
		return tPane;
	}
	
	private Pane botPane() {
		VBox bPane = new VBox();
		Button back = new Button("back");
		back.setOnAction(e -> {
			stage.setScene(new MainWindows(stage).getScene());
		});
		bPane.getChildren().addAll(back);
		bPane.setAlignment(Pos.TOP_CENTER);
		bPane.setPadding(new Insets(0,0,HEIGHT.getValue() /3,0));
		return bPane;
	}
	
	private Pane centerPane() {
		ScoreboardWindow board = new ScoreboardWindow(stage);
		board.getLayout().setStyle("-fx-background-color: transparent;");
		board.getLayout().setPadding(new Insets(0,WIDTH.getValue()/3,0,WIDTH.getValue()/3));;
		return board.getLayout();
	}
	public Scene getScene() {
		return scene;
	}

}
