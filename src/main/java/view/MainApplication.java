package main.java.view;
import javafx.application.Application;

import javafx.stage.Stage;
import main.java.controller.GameLoopImpl;
import main.java.controller.SoundManager;
import main.java.controller.SoundManagerImpl;
import static main.java.controller.GameEvent.*;

import javax.sound.sampled.LineUnavailableException;

public class MainApplication extends Application {
	
	@Override
	public void start(final Stage stage) throws Exception {

/*
		Displayable option = new PauseView(stage);*/
/*

		SoundManager s = new SoundManagerImpl();
		s.playSound(THEME);
		
*/
	
		Displayable mainWindows = new MainWindows(stage);
		stage.setScene(mainWindows.getScene());
		stage.getScene().getStylesheets().add("style.css");
		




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


>>>>>>> d71c7a120a383b15bebd219d67ede4c8a10d9d0b
	}
}
