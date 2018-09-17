package main.java.view;
import javafx.application.Application;

import javafx.stage.Stage;


public class MainApplication extends Application {
	
	@Override
	public void start(final Stage stage) throws Exception {


		Displayable mainWindows = new MainWindows(stage);
		stage.setScene(mainWindows.getScene());
		
		stage.getScene().getStylesheets().add("style.css");

		/*Displayable mainScene = new OptionWindows();
		Scene scene1 = new Scene(.getPane(), width, height);*/

		
	


	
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
