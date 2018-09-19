package main.java.controller;
import java.io.*;
import java.net.URL;
import javax.sound.sampled.*;
   

public enum Sounds {
	
	THEME("src/main/resources/sound/theme.wav"),
	
    
    
    GAMEOVER("src/main/resources/sound/gameover.wav"),
    
    
    LINE("src/main/resources/sound/line.wav"),
    
    
    MOVE("src/main/resources/sound/move.wav"),
    
    
    ROTATE("src/main/resources/sound/rotate.wav"),
    
    
    TETRIS("src/main/resources/sound/tetris.wav"),
    
    
    DROP("src/main/resources/sound/drop.wav");      
   
	
   public static enum Volume {
      MUTE, LOW, MEDIUM, HIGH
   }
   
   private Volume volume = Volume.LOW;
   
   
   private Clip clip;
   
   
   Sounds(String soundFileName) {
      try {
         
    	 File file = new File(soundFileName);
         AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(file.toURI().toURL());
         clip = AudioSystem.getClip();
         clip.open(audioInputStream);
      } catch (UnsupportedAudioFileException e) {
         e.printStackTrace();
      } catch (IOException e) {
         e.printStackTrace();
      } catch (LineUnavailableException e) {
         e.printStackTrace();
      }
   }
   
   // Play or stop the sounds
   public void playSound() {
      if (volume != Volume.MUTE) {
         clip.setFramePosition(0); 
         clip.start();     
      }
   }
   
   
   public void stopSound() {
	   clip.stop();
   }
   
   public void loopSound() {
	   clip.loop(Clip.LOOP_CONTINUOUSLY);
   }
   
   public void setVolume(Volume v) {
	   this.volume = v;
   }
   // pre-load all the sound files.
   static public void init() {
      values(); // calls the constructor 
   }
}
