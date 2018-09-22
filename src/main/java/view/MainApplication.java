package main.java.view;
import javafx.application.Application;

import javafx.stage.Stage;
import main.java.controller.Sound;





public class MainApplication extends Application {
	
	@Override
	public void start(final Stage stage) throws Exception {


		
		Sound.init();
		Sound.THEME.loopSound();

		
	
	
		Displayable mainWindows = new MainWindows(stage);

		stage.setScene(mainWindows.getScene());
		stage.getScene().getStylesheets().add("style.css");
		stage.setOnCloseRequest((e) -> {
			System.exit(0);
		});
		
		stage.show();
	}
}
