package main.java.model;

import java.util.List;

public interface Tetris {
	
	int getScore();
	
	int getLines();
	
	int getLevel();
	
	Tetromino getCurrentTetromino();
	
	List<Square> getMatrix();
	
	void update(double time);
	
}
