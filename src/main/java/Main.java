package main.java;

import java.nio.file.Paths;

import javafx.application.Application;
import main.java.view.MainApplication;
import main.java.view.MainWindows;
import main.java.view.ScoreboardWindow;

public class Main {

	public static void main(String args[]) {
		Application.launch(ScoreboardWindow.class, args);
	}
}
