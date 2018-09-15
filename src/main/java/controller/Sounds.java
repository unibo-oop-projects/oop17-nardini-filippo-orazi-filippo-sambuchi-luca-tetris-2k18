package main.java.controller;



import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

import javafx.scene.media.AudioClip;


public class Sounds {

	private static Sounds singleton;
	
	 public enum UsableSounds {

	       
	       DROP("/main/resources/drop.mp3"),
	       
	       
	       GAMEOVER("/main/resources/gameover.mp3"),
	       
	       
	       LINE("/main/resources/line.mp3"),
	       
	       
	       MOVE("/main/resources/move.mp3"),
	       
	       
	       
	       ROTATE("/main/resources/rotate.mp3"),
	       
	       
	       TETRIS("/main/resources/tetris.mp3"),
	       
	       
	       THEME("/main/resources/theme.mp3");
	       
	       
	       
	        
	        private final String path;

	    
	        UsableSounds(final String path) {
	            this.path = path;
	        }
	        
	        public String getpath() {
	            return this.path;
	        }
	        
	 }
	 
	 private Sounds() {
	 }
	 
	 
	 public static Sounds getInstance() {
	        if (Objects.isNull(singleton)) {
	            singleton = new Sounds();
	        }
	        return singleton;
	 }
	 
	 
	 public Optional<AudioClip> getSound(final UsableSounds sound) {
		 
	        if (Arrays.asList(UsableSounds.values()).contains(sound)) {
	        	  return Optional.of(new AudioClip(sound.getpath()));
	        }
	        return Optional.empty();
	}
	 
}

