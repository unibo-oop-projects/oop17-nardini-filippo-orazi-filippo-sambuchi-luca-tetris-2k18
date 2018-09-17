package main.java.view;
import javafx.application.Application;

import javafx.stage.Stage;
import main.java.controller.SoundManager;
import main.java.controller.SoundManagerImpl;
import static main.java.controller.GameEvent.*;

public class MainApplication extends Application {
	
	@Override
	public void start(final Stage stage) throws Exception {

<<<<<<< HEAD
		Displayable option = new PauseView(stage);
/*

		SoundManager s = new SoundManagerImpl();
		s.playSound(THEME);
		

		Displayable mainWindows = new MainWindows(stage);
		stage.setScene(mainWindows.getScene());
		stage.getScene().getStylesheets().add("style.css");

/*		Drawable option = new MainWindows();
		Scene scene = new Scene(option.getPane(), width, height);
>>>>>>> eab8792a9ce3d22f03bc4d1c852675ce8ac4108c
		
		

		/*Displayable mainScene = new OptionWindows();
		Scene scene1 = new Scene(.getPane(), width, height);*/


	/*	Button b = new Button("Press me");
		b.setOnMousePressed(event -> {
			GameViewImpl gameView = new GameViewImpl();
			Scene scene = gameView.getScene(width, height);
			scene.getStylesheets().add("style.css"); //TODO
			stage.setScene(scene);
		});
		stage.setScene(new Scene(b, width, height));
		stage.show();
		/* 

		Displayable option = new OptionWindows(stage);
>>>>>>> fe9f08f56df2afceb6c866392024e865c1a432ee
*/
		stage.setScene(option.getScene());
		stage.getScene().getStylesheets().add("style.css");
		stage.show();


	}

}
