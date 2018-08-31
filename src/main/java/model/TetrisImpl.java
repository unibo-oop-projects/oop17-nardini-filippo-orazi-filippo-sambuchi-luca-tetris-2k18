package main.java.model;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TetrisImpl implements Tetris {
	
	private final ScoreManager scoreManager;
	private final LevelManager levelManager;
	private final GravityManager gravityManager;
	private final List<Square> board;
	private Tetromino current;
	
	public TetrisImpl() {
		this.scoreManager = new ScoreManagerImpl(Arrays.asList(40, 100, 300, 1200));
		this.levelManager = (lines) -> lines / 10 + 1;
		this.gravityManager = (level) -> level;
		this.board = Collections.emptyList();
	}

	@Override
	public int getScore() {
		return scoreManager.getScore();
	}

	@Override
	public int getLines() {
		return scoreManager.getLines();
	}

	@Override
	public int getCurrentLevel() {
		return levelManager.get(scoreManager.getLines());
	}

	@Override
	public Tetromino getCurrentTetromino() {
		return current;
	}

	@Override
	public List<Square> getBoard() {
		return board;
	}

	@Override
	public void update(double time) {
		// TODO Auto-generated method stub

	}


	private double getGravity() {
		return gravityManager.get(getCurrentLevel());
	}
}
