package main.java.controller;


import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;


import javafx.scene.media.AudioClip;
public class Sounds {

	private static Sounds singleton;
    private final Map<AvailableSounds, AudioClip> soundsMap = new HashMap<>();

	
	 public enum AvailableSounds {

	        /**
	         * 
	         */
	       DROP("/main/resources/drop.mp3"),
	       
	       
	       GAMEOVER("/main/resources/gameover.mp3"),
	       
	       
	       LINE("/main/resources/line.mp3"),
	       
	       
	       MOVE("/main/resources/move.mp3"),
	       
	       
	       
	       ROTATE("/main/resources/rotate.mp3"),
	       
	       
	       TETRIS("/main/resources/tetris.mp3"),
	       
	       
	       THEME("/main/resources/theme.mp3");
	       
	       
	       
	        
	        private final String path;

	        /**
	         * @param path
	         *            the path for the sounds in the res folder
	         */
	        AvailableSounds(final String path) {
	            this.path = path;
	        }

	        /**
	         * @return the path of the sound
	         */
	        public String path() {
	            return this.path;
	    }
	 }
	 
	 private Sounds() {
	    }
}

