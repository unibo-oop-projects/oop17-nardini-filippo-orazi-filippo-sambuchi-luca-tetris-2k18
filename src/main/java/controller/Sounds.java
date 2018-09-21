package main.java.controller;

import java.io.*;
import javax.sound.sampled.*;

public enum Sounds {

	THEME("src/main/resources/sound/theme.wav"),

	GAMEOVER("src/main/resources/sound/gameover.wav"),

	LINE("src/main/resources/sound/line.wav"),

	MOVE("src/main/resources/sound/move.wav"),

	ROTATE("src/main/resources/sound/rotate.wav"),

	TETRIS("src/main/resources/sound/tetris.wav");

	private Clip clip;

	Sounds(final String soundFileName) {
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

	/**
	 * play the current Sounds
	 */
	public void playSound() {

		clip.setFramePosition(0);
		clip.start();

	}

	/**
	 * Stop the current Sounds
	 */
	public void stopSound() {
		clip.stop();
	}

	/**
	 * Loop the current Sounds
	 */
	public void loopSound() {
		clip.loop(Clip.LOOP_CONTINUOUSLY);
	}

	/**
	 *  pre-load all the sound files.
	 */
	static public void init() {
		values();  //calls the constructor
	}
}
