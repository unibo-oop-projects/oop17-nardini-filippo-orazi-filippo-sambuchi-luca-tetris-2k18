package main.java.controller;


import java.util.List;
import javax.sound.sampled.LineUnavailableException;



public class SoundManagerImpl implements SoundManager{

/*	private float volume ;
	private final Clip clip ;*/
	private Sounds action;
  /*  private  final FloatControl control ;*/
		
	
	public SoundManagerImpl() throws LineUnavailableException {
		
	}
	
	
	@Override
	public void playSound(Sounds action) {
		
	/*	if (Sounds.getInstance().getSound(action).isPresent()) {*/
	      action.playSound();
		  this.action = action;
		  
		
	}
	
	
	public void loopSound(Sounds action) {
		      action.loopSound();	
		}

	/*@Override
	public float getVolume() {
		return this.volume;
	}

	@Override
	public void setVolume(float volume) {
		/* float range = control.getMaximum() - control.getMinimum();
		 float effectiveVolume = (range * volume) + control.getMinimum();
		 control.setValue(effectiveVolume);
		 this.volume = effectiveVolume;
		
	}*/



	@Override
	public void playAllSounds(List<Sounds> actions) {
		actions.forEach(object -> this.playSound(object));
		
	}


	@Override
	public void pauseSound() {
		action.stopSound();
	}
			
	
}
