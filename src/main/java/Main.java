package main.java;

import java.awt.Toolkit;
import java.io.File;
import java.nio.file.Paths;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import main.java.view.Drawable;
import main.java.view.MainApplication;
import main.java.view.MainWindows;
import main.java.view.OptionWindows;
import main.java.view.ScoreboardWindow;

public class Main extends Application {
	private static double width = Toolkit.getDefaultToolkit().getScreenSize().getWidth()/1.5;
	private static double height = Toolkit.getDefaultToolkit().getScreenSize().getHeight()/1.25;	
	private char sep = File.separatorChar;
	

	@Override
	public void start(Stage stage) throws Exception {

		Drawable  mainWindows = new MainWindows();
		Scene scene = new Scene(mainWindows.getPane(), width, height);
		/* Non trova piu resources, fixalo please */
		
		scene.getStylesheets().add("style.css"); //TODO


		stage.setScene(scene);
		stage.show();
		
	//public static void main(String args[]) {
		//Application.launch(MainApplication.class, args);
	//}
}
