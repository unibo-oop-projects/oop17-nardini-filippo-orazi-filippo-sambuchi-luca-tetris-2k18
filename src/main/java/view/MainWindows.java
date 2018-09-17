package main.java.view;
import javafx.application.Application;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.TilePane;
import javafx.stage.Stage;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.Node;

public class MainWindows implements Drawable {
	private static double width = Toolkit.getDefaultToolkit().getScreenSize().getWidth();
	private static double height = Toolkit.getDefaultToolkit().getScreenSize().getHeight();	
	private List<Button> buttonsList ;
	private final BorderPane layout;
	private Stage stage;
	public MainWindows(Stage stage) {
		this.stage = stage;
		layout = new BorderPane();
		layout.setTop(titleZone());;
		layout.setLeft(null);
	
		layout.setCenter(centerZone());
		//layout.setRight(inputZone());
		layout.setBottom(null);
	}
	
	@Override
	public Pane getPane() {
		// TODO Auto-generated method stub
		return layout;
	}

	public Node centerZone() {

		TilePane cPane = new TilePane();
		cPane.setOrientation(Orientation.VERTICAL);
		cPane.setAlignment(Pos.CENTER);
		cPane.setVgap(25);
		
		buttonsList = new ArrayList<>();
		buttonsList.add(new Button("SINGLE PLAYER"));
		buttonsList.add(new Button("HIGHSCORE"));
		buttonsList.add(new Button("OPTIONS"));
		buttonsList.add(new Button("EXIT"));
		buttonsList.get(1).setOnAction(e -> {
			 Stage scoreBoard = new Stage();
			 scoreBoard.setTitle("Score board");
			 ScoreboardWindow scoreB= new ScoreboardWindow(scoreBoard);	
			 scoreBoard.setScene(scoreB.getScene());
			 scoreBoard.show();
		});
		for(int i=0 ; i< buttonsList.size() ; i++) {
			buttonsList.get(i).getStyleClass().add("buttonsMenu");
		}
		buttonsList.get(2).setOnAction(e -> {
			try {
				stage.setScene(new OptionWindows().getScene(width, height));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}) ;
		buttonsList.forEach(b -> cPane.getChildren().add(b));
		
		
		return cPane;
	}
	
	
	public Node titleZone() {
		    FlowPane tPane = new FlowPane(Orientation.HORIZONTAL,width/40,height/30);
	        tPane.setAlignment(Pos.TOP_CENTER);
			Label title = new Label("TETRIS");
			title.getStyleClass().add("mainTitle");	
			tPane.getChildren().add(title);
			return tPane;
	}
	

}
