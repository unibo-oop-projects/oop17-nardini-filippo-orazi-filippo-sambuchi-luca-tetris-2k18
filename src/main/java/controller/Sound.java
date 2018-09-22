package main.java.controller;

import java.io.*;
import javax.sound.sampled.*;

public enum Sound {

	THEME("theme.wav"),

	GAMEOVER("gameover.wav"),

	LINE("line.wav"),

	MOVE("move.wav"),

	ROTATE("rotate.wav"),

	TETRIS("tetris.wav");

	private Clip clip;

	private Sound(final String soundFileName) {
		try {
			InputStream in = this.getClass().getClassLoader().getResourceAsStream(soundFileName);
			AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new BufferedInputStream(in));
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
