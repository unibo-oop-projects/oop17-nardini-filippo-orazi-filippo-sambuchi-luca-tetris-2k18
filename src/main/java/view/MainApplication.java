package main.java.view;
import javafx.application.Application;

import javafx.stage.Stage;
import main.java.controller.GameLoopImpl;


public class MainApplication extends Application {
	
	@Override
	public void start(final Stage stage) throws Exception {

		
		GameViewImpl gameView = new GameViewImpl(null, stage);
		stage.setScene(gameView.getScene());
		stage.getScene().getStylesheets().add("style.css");

		stage.show();
	}
}
