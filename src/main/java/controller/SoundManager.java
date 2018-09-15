package main.java.controller;

import java.util.List;

public interface SoundManager {
	
	/*final Task task = new Task() {

        @Override
        protected Object call() throws Exception {
            int s = INDEFINITE;
            AudioClip audio = new AudioClip(getClass().getResource("aquarium.mp3").toExternalForm());
            audio.setVolume(0.5f);
            audio.setCycleCount(s);
            audio.play();
            return null;
        }
    };
    Thread thread = new Thread(task);
    thread.start();*/
	
	 void playSound(final GameObject action);
	 
	 
	 
	 default void playAllSounds(final List<GameObject> actions) {
	        actions.forEach(object -> this.playSound(object));
	   }
	 
	 
	/*gravity*/
	
	/*hold (ricordarsi regole)*/
	
	

}
