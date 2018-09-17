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


		Drawable mainWindows = new MainWindows(stage);
		Scene scene = new Scene(mainWindows.getPane(), width, height);

		Displayable mainScene = new OptionWindows();
		Scene scene = new Scene(option.getPane(), width, height);

		
		scene.getStylesheets().add("style.css"); //TODO


		stage.setScene(scene);
/*=======
		Button b = new Button("Press me");
		b.setOnMousePressed(event -> {
			GameViewImpl gameView = new GameViewImpl();
			Scene scene = gameView.getScene(width, height);
			scene.getStylesheets().add("style.css"); //TODO
			stage.setScene(scene);
		});
		stage.setScene(new Scene(b, width, height));
>>>>>>> 4e03a73bf7b4f95c8a98f19da1f62af48eb6d52c*/
		stage.show();

	}

}
