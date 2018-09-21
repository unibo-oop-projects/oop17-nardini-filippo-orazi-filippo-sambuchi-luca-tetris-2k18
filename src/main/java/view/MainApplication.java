package main.java.view;
import javafx.application.Application;

import javafx.stage.Stage;
import main.java.controller.Sounds;





public class MainApplication extends Application {
	
	@Override
	public void start(final Stage stage) throws Exception {


		
		Sounds.init();
		Sounds.THEME.loopSound();
		//SoundManagerImpl sm = new SoundManagerImpl();
		//sm.loopSound(THEME);
		
	
	
		Displayable mainWindows = new MainWindows(stage);

		stage.setScene(mainWindows.getScene());
		stage.getScene().getStylesheets().add("style.css");
		stage.setOnCloseRequest((e) -> {
			System.exit(0);
		});
		




	/*	Button b = new Button("Press me");
		b.setOnMousePressed(event -> {
			GameViewImpl gameView = new GameViewImpl();
			Scene scene = gameView.getScene(width, height);
			scene.getStylesheets().add("style.css"); //TODO
			stage.setScene(scene);
		});
		stage.setScene(new Scene(b, width, height));
		stage.show();
<<<<<<< HEAD
=======
		/* 

		Displayable option = new OptionWindows(stage);
>>>>>>> fe9f08f56df2afceb6c866392024e865c1a432ee
*/
		
		stage.show();
	}
}
