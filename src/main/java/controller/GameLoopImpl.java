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

public class GameLoopImpl extends Thread implements GameLoop{
	private static final double frameRate = 1000.0 / 60;

	private boolean running;
	private boolean paused;
	final private Tetris game;
	final private GameViewImpl view;
	final Stage stage;
	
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
			if (isPaused()) {
				this.gamePaused();
			}else {
				double thisTime = System.currentTimeMillis();
				double elapsed = thisTime - lastKnownTime;
				lastKnownTime = thisTime;
					
				//System.out.println(elapsed);
				while( elapsed > 1 / frameRate) {
					//System.out.println("CICLO IMPORTANTE!");
					//double delta = Math.min(elapsed, frameRate);
					List<Input> inputs = view.getInputs();
					inputs.forEach(i -> System.out.println(i.name()));
					game.sendInput(inputs);
					game.update(1 / frameRate); 
					elapsed -= (1 / frameRate);
					this.renderGame();
				}
			}	  
		}
		gameOver();
	}
	
	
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

	public boolean isPaused() {
		return this.paused;
	}
	
	public boolean isRunning() {
		return this.running;
	}

	private void gamePaused() {
		
		this.paused=false;
	}

	private void renderGame() {
		Platform.runLater(() -> {
			view.updateScore(game.getScore());
			view.updateLines(game.getLines());
			view.updateLevel(game.getCurrentLevel());
			view.updateBoard(game.getBoard());
			view.updateNext(game.getNext().get(0));
			//	view.updateHold();//TODO
		});
	}

	@Override
	public void start() {
		super.start();
		this.running=true;
	}


	@Override
	public void togglePause() {
		this.paused=!this.paused;
	}
	
	public Displayable getView() {
		return view;
	}

}
