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

public class OptionWindows  extends Application implements Drawable {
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
		primaryStage.setTitle("Tetris - Option");
		TilePane layout = new TilePane();
		layout.setOrientation(Orientation.VERTICAL);
		layout.setAlignment(Pos.CENTER);
		layout.setVgap(15);
		
		Label title = new Label("OPTIONS");
		buttonsList = new ArrayList<>();
		buttonsList.add(new Button("MUSIC"));
		buttonsList.add(new Button("CONTROL"));
		buttonsList.add(new Button("CREDITS"));
		buttonsList.add(new Button("BACK"));
		layout.getChildren().add(title);
		buttonsList.forEach(b -> {
									layout.getChildren().add(b);
									});
		
		Scene scene = new Scene(layout,width/1.5,height/1.25);
		scene.getStylesheets().add(this.getClass().getResource("\\OptionWindowStyle.css").toString());
		primaryStage.setScene(scene);
		primaryStage.show();
	}
	

}
