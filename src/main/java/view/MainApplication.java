package main.java.view;

import java.awt.Toolkit;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class MainApplication extends Application {
	private static double width = Toolkit.getDefaultToolkit().getScreenSize().getWidth()/1.5;
	private static double height = Toolkit.getDefaultToolkit().getScreenSize().getHeight()/1.25;	
	
	@Override
	public void start(final Stage stage) throws Exception {

		Displayable option = new OptionWindows(stage);
		stage.setScene(option.getScene());
		stage.getScene().getStylesheets().add("style.css");
/*=======
=======
/*		Drawable option = new MainWindows();
		Scene scene = new Scene(option.getPane(), width, height);
		
		scene.getStylesheets().add("style.css"); //TODO


		stage.setScene(scene);
	

>>>>>>> eab8792a9ce3d22f03bc4d1c852675ce8ac4108c
		Button b = new Button("Press me");
		b.setOnMousePressed(event -> {
			GameViewImpl gameView = new GameViewImpl();
			Scene scene = gameView.getScene(width, height);
			scene.getStylesheets().add("style.css"); //TODO
			stage.setScene(scene);
		});*/
		stage.show();
	}

}
