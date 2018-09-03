package main.java.controller;

public class GameLoopImpl implements GameLoop{
	private boolean running;
	private boolean paused = false;
/*	
 * still not developed
 * 
 * private Model model;
 * private View view;
 * private InputHandler inputHandler;
 * private List<Input> GameAction;
*/	
	public void run() {
		//double t = 0;			not sure if we need the passed time
		final double frameRate = 1 /60.0;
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
					//GameAction = iH.handler();
					//this.updateGame(GameAction, elapsed); 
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
		// TODO Auto-generated method stub
		
	}

	private void updateGame(double elapsed) {
		// TODO Auto-generated method stub
		
	}

	private void inputHandler() {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void start() {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void togglePause() {
		this.paused=!this.paused;
	}

}
