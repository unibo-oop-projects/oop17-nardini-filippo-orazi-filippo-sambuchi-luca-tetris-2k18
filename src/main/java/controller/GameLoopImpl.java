package main.java.controller;
import main.java.view.Displayable;
import main.java.view.GameOverWindow;
import main.java.view.GameViewImpl;
import main.java.view.HighScoreForm;

import java.util.List;

import javafx.application.Platform;
import javafx.stage.Stage;
import main.java.model.FileScoreboard;
import main.java.model.Input;
import main.java.model.Tetris;

/**the GameLoop class manages the life of the game: calls the model Update and
 * the view render, giving them the information they need.
 * Uses a defined max frame rate set at 60 FPS, the view and the Model 
 * change at this rate. 
 * 
 */
public class GameLoopImpl extends Thread implements GameLoop{
	private static final double frameRate = 1000.0 / 60;

	private boolean running;
	private boolean paused;
	final private Tetris game;
	final private GameViewImpl view;
	final Stage stage;
	
	/**class constructor
	 * 
	 * @param game the Model reference
	 * @param stage the stage used for the view
	 */
	public GameLoopImpl(Tetris game, Stage stage){
		super();
		this.game = game;
		this.view = new GameViewImpl(this, stage);
		this.paused = false;
		this.stage = stage;
	}
	
	public void run() {
		//System.out.println("RUN!");
		double lastKnownTime = System.currentTimeMillis();
		while (running) {
			//System.out.println("RUNNING!");
			if (!isPaused()) {
				double thisTime = System.currentTimeMillis();
				double elapsed = thisTime - lastKnownTime;
				lastKnownTime = thisTime;
					
				//System.out.println(elapsed);
				while( elapsed > 1 / frameRate) {
					//System.out.println("CICLO IMPORTANTE!");
					//double delta = Math.min(elapsed, frameRate);
					List<Input> inputs = view.getInputs();
					game.sendInput(inputs);
					game.update(1 / frameRate); 
					elapsed -= (1 / frameRate);
					this.renderGame();
				}
			}	  
		}
		gameOver();
	}

	public boolean isPaused() {
		return this.paused;
	}
	
	public boolean isRunning() {
		return this.running;
	}


	@Override
	public void start() {
		super.start();
		this.running=true;
	}


	public void togglePause() {
		this.paused=!this.paused;
	}
	
	
	public Displayable getView() {
		return view;
	}	
	  
	
	/**manages what happens after the end game
	 * 
	 */
	private void gameOver() {
		if(new FileScoreboard().listCurrent()
								.stream()
								.filter(t -> t.getScore()<game.getScore())
								.count() < 10) {
			stage.setScene(new HighScoreForm(stage, game.getScore()).getScene());
		}else {
			stage.setScene(new GameOverWindow(stage).getScene());
		}
		this.interrupt();
	}
	/**calls the metod to refresh the view
	 * 
	 */
	private void renderGame() {
		Platform.runLater(() -> {
			view.updateScore(game.getScore());
			view.updateLines(game.getLines());
			view.updateLevel(game.getCurrentLevel());
			view.updateBoard(game.getBoard());
			view.updateNext(game.getNext().get(0));
			if (game.getHold().isPresent()) {
				view.updateHold(game.getHold().get());//TODO
			}
		});
	}
}