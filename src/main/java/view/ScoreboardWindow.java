package main.java.view;

import java.awt.Toolkit;
import java.io.File;
import java.nio.file.Paths;
import java.util.Map;
import java.util.stream.Stream;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.Window;

import com.google.common.collect.ImmutableMap;
import com.oracle.tools.packager.Platform;

public class ScoreboardWindow extends Application{
	private static double width = Toolkit.getDefaultToolkit().getScreenSize().getWidth()/5;
	private static double height = Toolkit.getDefaultToolkit().getScreenSize().getHeight()/2.25;	
	private final char sep = File.separatorChar;
	BorderPane layout;
	Stage stage;

	@Override
	public void start(Stage stage) throws Exception {
		layout = new BorderPane();
		layout.setPadding(new Insets(0,width/8,0,width/8));
		this.stage=stage;
		Label title = new Label("Top Scores");
		title.getStyleClass().add("sub-title-label");
		TilePane top = new TilePane(title);
		top.setAlignment(Pos.CENTER);
		layout.setTop(top);		
		exitBot();
		playerPoint();
		Scene scene = new Scene(layout, width, height);/*
		System.out.println(Paths.get("").toAbsolutePath().toString()+sep+"src"+sep+"main"+sep+"resources"+sep+"css"+sep+"OptionWindowStyle.css");
		scene.getStylesheets().add(this.getClass().getResource(Paths.get("").toAbsolutePath().toString()+sep+"src"+sep+"main"+sep+"resources"+sep+"css"+sep+"OptionWindowStyle.css").toString()); //TODO
		*/
		scene.getStylesheets().add("OptionWindowStyle.css");
		stage.setScene(scene);
		stage.show();
	}
	
	private void exitBot() {
		TilePane bot = new TilePane();
		bot.setPadding(new Insets(0,0,height/30,0));
		bot.setAlignment(Pos.CENTER);
		bot.setOrientation(Orientation.HORIZONTAL);
		Button exit = new Button("Exit");
		exit.setOnAction(e -> {
			stage.close();
		});
		bot.getChildren().addAll(exit);
		layout.setBottom(bot);
	}	


	private void playerPoint() {
		VBox nameColumn = new VBox();
		VBox pointColumn = new VBox();
	
		getTopPlayer().forEach((name, point) ->{
						nameColumn.getChildren().add(new Label(name));
						pointColumn.getChildren().add(new Label(point.toString()));
						});
		layout.setLeft(nameColumn);
		layout.setRight(pointColumn);
	}
	
	//used for debug TODO put it as a test
	private ImmutableMap<String, Integer> getTopPlayer() {
		// TODO Auto-generated method stub
		return new ImmutableMap.Builder<String, Integer>().put("fran", 1020).put("lo", 134).put("hola",0).build() ;
	}

}
