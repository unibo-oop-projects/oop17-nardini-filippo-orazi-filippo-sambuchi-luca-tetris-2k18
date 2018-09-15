package main.java.view;

import java.awt.Toolkit;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApplication extends Application {
	private static double width = Toolkit.getDefaultToolkit().getScreenSize().getWidth()/1.5;
	private static double height = Toolkit.getDefaultToolkit().getScreenSize().getHeight()/1.25;	

	@Override
	public void start(final Stage stage) throws Exception {
<<<<<<< HEAD
		GameViewImpl gameView = new GameViewImpl();
		gameView.updateScore(12500);
		gameView.updateLines(46);
		gameView.updateLevel(5);
		
		stage.setScene(new Scene(gameView.getPane()), 500, 500);
=======
		Drawable option = new OptionWindows();

		Scene scene = new Scene(option.getPane(), width, height);
		scene.getStylesheets().add(this.getClass().getResource("\\OptionWindowStyle.css").toString()); //TODO

		stage.setScene(scene);
>>>>>>> c3b3a2b0e96537d6871b1621f5a14ba2f836a448
		stage.show();
	}

}
