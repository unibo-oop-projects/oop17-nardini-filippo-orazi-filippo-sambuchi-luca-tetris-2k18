package main.java.view;

import java.util.List;

import main.java.model.Input;
import main.java.model.Tetromino;

interface GameView {
	
	void updateScore(int score);
	
	void updateLines(int lines);
	
	void updateLevel(int level);

	List<Input> getInputs();
	
	void draw(Tetromino t);
		
	default void drawAll(List<Tetromino> tetrominos) {
		tetrominos.forEach(this::draw);
	}
}
