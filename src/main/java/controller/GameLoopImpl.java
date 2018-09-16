package main.java.controller;

import main.java.model.Tetris;

public class GameLoopImpl implements GameLoop{
	private static final double frameRate = 1 /60.0;

	private boolean running;
	private boolean paused = false;
	double lastKnownTime= System.currentTimeMillis();
	final private Tetris game;
	//private InputHandler iH;
/*	
 * still not developed TODO
 * 
 * private View view;
 * 
 * 
*/	
	GameLoopImpl(Tetris game /*, View view */){
		this.game = game;
		//this.view = view; TODO
	}
	
	public void run() {
		//double t = 0;			not sure if we need the passed time

		double lastKnownTime= System.currentTimeMillis();
		while (running)
		{
			if (isPaused()) {
				this.gamePaused();
			}else {
				double thisTime = System.currentTimeMillis();
				double elapsed = thisTime - lastKnownTime;
				lastKnownTime = thisTime;  
				
				while( elapsed > 0.0) {
					double delta = Math.min(elapsed, frameRate);
					/*gameAction = iH.handler();*/
					game.sendInput(null);
					game.update(elapsed); 
					elapsed -= delta;
					//t += delta;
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
		// TODO
		this.paused=false;
	}

	private void renderGame() {
		/*void updateScore(int score);
		
		void updateLines(int lines);
		
		void updateLevel(int level);
		*/
	}

	private void inputHandler() {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void start() {
		this.running=true;
		this.run();
	}


	@Override
	public void togglePause() {
		this.paused=!this.paused;
	}

}
