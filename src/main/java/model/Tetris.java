package main.java.model;

import java.util.List;

public interface Tetris {
	
	int getScore();
	
	int getLines();
	
	int getCurrentLevel();
	
	Tetromino getCurrentTetromino();
	
	List<Square> getBoard();
	
//	GameStatus getGameStatus();
	
	void update(double time);
	
}
