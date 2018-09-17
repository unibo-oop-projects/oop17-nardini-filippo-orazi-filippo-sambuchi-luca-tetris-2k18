package main.java.controller;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.List;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import com.sun.jmx.snmp.tasks.Task;


public class SoundManagerImpl implements SoundManager{

	private float volume ;
	private final Clip clip ;
	private GameEvent action;
  /*  private  final FloatControl control ;*/
		
	
	public SoundManagerImpl() throws LineUnavailableException {
		clip = AudioSystem.getClip();
	/*	control = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);*/
	}
	
	
	@Override
	public void playSound(GameEvent action) {
		
		  this.action = action;
		 /* if (Sounds.getInstance().getSound(action).isPresent()) {*/
              Sounds.getInstance().getSound(action).get().play();
		/*  }*/
		
	}

	@Override
	public float getVolume() {
		return this.volume;
	}

	@Override
	public void setVolume(float volume) {
		/* float range = control.getMaximum() - control.getMinimum();
		 float effectiveVolume = (range * volume) + control.getMinimum();
		 control.setValue(effectiveVolume);
		 this.volume = effectiveVolume;*/
		
	}



	@Override
	public void playAllSounds(List<GameEvent> actions) {
		actions.forEach(object -> this.playSound(object));
		
	}


	@Override
	public void pauseSound() {
		Sounds.getInstance().getSound(action).get().stop();
		
	}
			
	 public void loop(GameEvent action) throws MalformedURLException, UnsupportedAudioFileException, IOException, LineUnavailableException{
		 File file = new File(action.getpath());
         AudioInputStream ais = AudioSystem.getAudioInputStream(file.toURI().toURL());
         clip.open(ais);
         clip.loop(Clip.LOOP_CONTINUOUSLY);
     }


	

  /*  public void theme() {
    	final Task theme = new Task() {

            @Override
            protected Object call() throws Exception {
                int s = INDEFINITE;
                AudioClip audio = new AudioClip(getClass().getResource("theme.mp3").toExternalForm());
                audio.setVolume(0.5f);
                audio.setCycleCount(s);
                audio.play();
                return null;
            }

			@Override
			public void run() {
				
				
			}

			@Override
			public void cancel() {
				// TODO Auto-generated method stub
				
			}

        };
		Thread thread = new Thread(theme);
		thread.start();
    }*/
	
}
