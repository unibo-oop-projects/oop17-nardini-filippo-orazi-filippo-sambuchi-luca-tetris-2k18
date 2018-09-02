package main.java.controller;

public class GameLoop {
	private boolean running;
	private boolean paused = false;
	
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
					this.inputHandler();
					this.updateGame(elapsed); 
					elapsed -= delta;
					//t += delta;
				}
			 this.renderGame();
			}	  
		}
	}
	
	
	public boolean isPaused() {
		return paused;
	}
	
	public boolean isRunning() {
		return running;
	}

	private void gamePaused() {
		// TODO Auto-generated method stub
		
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

}
