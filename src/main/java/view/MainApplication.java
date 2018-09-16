package main.java.view;

import java.awt.Toolkit;
import java.io.File;
import java.nio.file.Paths;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApplication extends Application {
	private static double width = Toolkit.getDefaultToolkit().getScreenSize().getWidth()/1.5;
	private static double height = Toolkit.getDefaultToolkit().getScreenSize().getHeight()/1.25;	
	private char sep = File.separatorChar;
	@Override
	public void start(final Stage stage) throws Exception {
		GameViewImpl gameView = new GameViewImpl();

		Scene scene = new Scene(gameView.getPane(), width, height);
		/* Non trova piu resources, fixalo please */
		//scene.getStylesheets().add(this.getClass().getResource("\\OptionWindowStyle.css").toString()); //TODO
		
		scene.getStylesheets().add(this.getClass().getResource("").toString()); //TODO


		stage.setScene(scene);
		stage.show();
	}

}
