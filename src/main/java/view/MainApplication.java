package main.java.view;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApplication extends Application {

	@Override
	public void start(final Stage stage) throws Exception {
		GameViewImpl gameView = new GameViewImpl();
		gameView.updateScore(12500);
		gameView.updateLines(46);
		gameView.updateLevel(5);

		Scene scene = new Scene(gameView.getPane(), 400, 400);

		stage.setScene(scene);
		stage.show();
	}

}
