package main.java.view;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import main.java.model.Input;
import main.java.model.Tetromino;

public class GameViewImpl implements GameView, Drawable {
	
	private final BorderPane main;
	private final HBox top;
	private final HBox bottom;
	private final VBox right ;
	private final Text score = new Text();
	private final Text lines = new Text();
	private final Text level = new Text();

	public GameViewImpl() {
		this.main = new BorderPane();
		this.top = new HBox();
		this.top.getChildren().addAll(
				IntStream.range(1, 5)
				.mapToObj(i -> new Button(new Integer(i).toString()))
				.collect(Collectors.toList()));
		this.bottom = new HBox();
		this.bottom.getChildren().addAll(
				IntStream.range(1, 10)
				.mapToObj(i -> new Button(new Integer(i).toString()))
				.collect(Collectors.toList()));
		this.right = new VBox();
		this.right.setAlignment(Pos.TOP_CENTER);
		this.right.setPadding(new Insets(50, 50, 0, 50));
		this.right.setSpacing(20);
		this.right.getChildren().addAll(score, lines, level);
		
//		this.score.setTextAlignment(TextAlignment.RIGHT);
//		this.lines.setTextAlignment(TextAlignment.CENTER);
//		this.level.setTextAlignment(TextAlignment.LEFT);
		
		this.main.setTop(top);
		this.main.setBottom(bottom);
		this.main.setRight(right);
		this.main.setCenter(new Button("Center"));
	}

	@Override
	public void updateScore(int score) {
		this.score.setText(new Integer(score).toString());
	}

	@Override
	public void updateLines(int lines) {
		this.lines.setText(new Integer(lines).toString());		
	}

	@Override
	public void updateLevel(int level) {
		this.level.setText(new Integer(level).toString());		
	}

	@Override
	public List<Input> getInputs() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void draw(Tetromino t) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Pane getPane() {
		return this.main;
	}

}
