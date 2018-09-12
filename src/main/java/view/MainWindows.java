package main.java.view;
import javafx.application.Application;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.TilePane;
import javafx.stage.Stage;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;

public class MainWindows  extends Application implements Drawable {
	private static double width = Toolkit.getDefaultToolkit().getScreenSize().getWidth();
	private static double height = Toolkit.getDefaultToolkit().getScreenSize().getHeight();	
	List<Button> buttonsList ;
	
	@Override
	public Pane getPane() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void start(Stage primaryStage) throws Exception {

		TilePane layout = new TilePane();
		layout.setOrientation(Orientation.VERTICAL);
		layout.setAlignment(Pos.BOTTOM_CENTER);
		layout.setVgap(15);
		
		Label title = new Label("TETRIS");
		buttonsList = new ArrayList<>();
		buttonsList.add(new Button("SINGLE PLAYER"));
		buttonsList.add(new Button("MULTI PLAYER"));
		buttonsList.add(new Button("HIGHSCORE"));
		buttonsList.add(new Button("OPTIONS"));
		buttonsList.add(new Button("EXIT"));
		layout.getChildren().add(title);
		buttonsList.forEach(b -> layout.getChildren().add(b));
		
		Scene mainScene= new Scene(layout,width/1.5,height/1.25);
		mainScene.getStylesheets().add("MainStyle.css");
		primaryStage.setScene(mainScene);
		primaryStage.show();
	}
	

}
