package main.java.view;

import java.util.List;

import main.java.model.Input;
import main.java.model.Shape;
import main.java.model.Square;

interface GameView {
	
	void updateScore(int score);
	
	void updateLines(int lines);
	
	void updateLevel(int level);
	
	void updateBoard(List<Square> board);
	
	void updateNext(Shape next);
	
	void updateHold(Shape shape);
	
	List<Input> getInputs();
}
