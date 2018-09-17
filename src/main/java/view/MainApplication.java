package main.java.view;
import javafx.application.Application;

import javafx.stage.Stage;


public class MainApplication extends Application {
	
	@Override
	public void start(final Stage stage) throws Exception {

		Displayable option = new OptionWindows(stage);
		stage.setScene(option.getScene());
		stage.getScene().getStylesheets().add("style.css");

		stage.show();

	}

}
