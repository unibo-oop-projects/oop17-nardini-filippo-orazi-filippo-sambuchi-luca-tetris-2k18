package main.java.view;

import java.awt.Toolkit;
import java.util.Map;
import java.util.stream.Stream;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import com.google.common.collect.ImmutableMap;

public class ScoreboardWindow extends Application{
	private static double width = Toolkit.getDefaultToolkit().getScreenSize().getWidth()/5;
	private static double height = Toolkit.getDefaultToolkit().getScreenSize().getHeight()/2.25;	

	@Override
	public void start(Stage stage) throws Exception {
		BorderPane layout = new BorderPane();
		Label title = new Label("Top Scores");
		title.getStyleClass().add("sub-title-label");
		TilePane top = new TilePane(title);
		top.setAlignment(Pos.CENTER);
		layout.setTop(top);
		VBox nameColumn = new VBox();
		VBox pointColumn = new VBox();
		getTopPlayer().forEach((name, point) ->{
						nameColumn.getChildren().add(new Label(name));
						pointColumn.getChildren().add(new Label(point.toString()));
						});
		layout.setLeft(nameColumn);
		layout.setRight(pointColumn);
		Scene scene = new Scene(layout, width, height);
		scene.getStylesheets().add(this.getClass().getResource("\\OptionWindowStyle.css").toString()); //TODO
		stage.setScene(scene);
		stage.show();
	}

	private ImmutableMap<String, Integer> getTopPlayer() {
		// TODO Auto-generated method stub
		return new ImmutableMap.Builder<String, Integer>().put("fran", 1020).put("lo", 134).put("hola",0).build() ;
	}

}
