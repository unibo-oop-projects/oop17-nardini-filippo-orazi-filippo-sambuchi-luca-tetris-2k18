package main.java;

import javax.sound.sampled.LineUnavailableException;

import javafx.application.Application;
import main.java.controller.GameEvent;
import main.java.controller.SoundManagerImpl;
import main.java.view.MainApplication;

public class Main {

	public static void main(String args[]) {
		Application.launch(MainApplication.class, args);
		try {
			SoundManagerImpl sound =new SoundManagerImpl();
		} catch (LineUnavailableException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	}
}
