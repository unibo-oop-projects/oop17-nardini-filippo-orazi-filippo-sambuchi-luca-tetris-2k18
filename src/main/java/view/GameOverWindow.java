package main.java.view;

import static main.java.view.Dimensions.HEIGHT;
import static main.java.view.Dimensions.WIDTH;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import main.java.model.FileScoreboard;

public class GameOverWindow implements Displayable {
	private Scene scene;
	private BorderPane layout;
	
	public GameOverWindow (Stage stage) {
		layout = new BorderPane();
		Label title = new Label("GAME OVER");
		title.getStyleClass().addAll("title","newhighscore","-fx-font-size: 100");
		Label sorry = new Label("I'm really sorry\nyou seemed good at this game");
		Button back = new Button("back");
		layout.setCenter(new ScoreboardWindow(stage).getLayout());
		back.setOnAction(e -> {
			stage.setScene(new MainWindows(stage).getScene());
		});
		sorry.getStyleClass().add("sub-title-label");
		layout.setPadding(new Insets(HEIGHT.getValue()/10,0 ,HEIGHT.getValue() /3,0 ));
		layout.setTop(title);
		layout.setBottom(back);
		scene = new Scene(layout, WIDTH.getValue(), HEIGHT.getValue());
		scene.getStylesheets().add("style.css");
		
	}
	
	public Scene getScene() {
		return scene;
	}

}
