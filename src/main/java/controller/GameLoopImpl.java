package main.java.controller;
import main.java.view.Displayable;
import main.java.view.GameViewImpl;
import javafx.stage.Stage;
import main.java.model.Tetris;

public class GameLoopImpl extends Thread implements GameLoop{
	private static final double frameRate = 1 /60.0;

	private boolean running;
	private boolean paused;
	final private Tetris game;
	final private GameViewImpl view;
	
	public GameLoopImpl(Tetris game, Stage stage){
		super();
		this.game = game;
		this.view = new GameViewImpl(this, stage);
		this.paused = false;
	}
	
	public void run() {
		//System.out.println("RUN!");
		double lastKnownTime= System.currentTimeMillis();
		while (running) {
			//System.out.println("RUNNING!");
			if (isPaused()) {
				this.gamePaused();
			}else {
				double thisTime = System.currentTimeMillis();
				double elapsed = thisTime - lastKnownTime;
				lastKnownTime = thisTime;  
				
				//System.out.println(elapsed);
				while( elapsed > 0.0) {
					System.out.println("CICLO IMPORTANTE!");
					double delta = Math.min(elapsed, frameRate);
					game.sendInput(view.getInputs());
					game.update(delta); 
					elapsed -= delta;
				}
				this.renderGame();
			}	  
		}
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
		view.updateScore(game.getScore());
		view.updateLines(game.getLines());
		view.updateLevel(game.getCurrentLevel());
		view.updateBoard(game.getBoard());
		view.updateNext(game.getNext().get(0));
	//	view.updateHold();//TODO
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
