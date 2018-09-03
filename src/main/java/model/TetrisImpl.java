package main.java.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Implementation of the model interface.
 * It uses the Strategy pattern in order to control the behavior of the score,
 * level and gravity. This version of the tetris uses the following rules:
 * - score per line(s) cleared = <40|100|300|1200> * (level + 1)
 *									1	2	3	4	lines cleared
 *   the more lines are cleared at once the more will be the reward;
 * - level = lines cleared / 10 + 1
 * - gravity = TODO
 */
public class TetrisImpl implements Tetris {
	
	private final ScoreManager scoreManager;
	private final LevelManager levelManager;
	private final GravityManager gravityManager;
	private final List<Input> inputs;
	private final List<Square> board;
	private Tetromino current;
	private int lines;
	private int currentScore;
	
	/**
	 * Class constructor.
	 */
	public TetrisImpl() {
		this.scoreManager = new ScoreManager() {
			
			private final List<Integer> pointsList = Arrays.asList(40, 100, 300, 1200);
			private final Map<Integer, Integer> points = 
					pointsList.stream()
					.collect(Collectors.toMap((i) -> pointsList.indexOf(i) + 1,
							Function.identity()));
			
			@Override
			public int get(int n, int level) {
				return points.get(n) * (level + 1);
			}
		};
		this.levelManager = (lines) -> lines / 10 + 1;
		this.gravityManager = (level) -> 48/60;
		this.inputs = new ArrayList<>();
		this.board = new ArrayList<>();
	}

	/**
	 * Getter for the current score.
	 */
	@Override
	public int getScore() {
		return this.currentScore;
	}

	/**
	 * Getter for the cleared lines.
	 */
	@Override
	public int getLines() {
		return this.lines;
	}

	/**
	 * Getter for the current level.
	 */
	@Override
	public int getCurrentLevel() {
		return levelManager.get(this.lines);
	}

	/**
	 * Getter for the current tetromino.
	 */
	@Override
	public Tetromino getCurrentTetromino() {
		return current;
	}

	/**
	 * Getter for the board.
	 */
	@Override
	public List<Square> getBoard() {
		return board;
	}
	
	public void getInputs(List<Input> inputs) {
		this.inputs.addAll(inputs);
	}

	/**
	 * Function that updates the state of the game.
	 * @param time
	 */
	@Override
	public void update(double time) {
		double gravity = getGravity();
		while (time > gravity);
	}
	
	/**
	 * Adds points to the score according to the score manager.
	 * @param n	amount of lines cleared
	 */
	private void addPoints(int n) {
		this.currentScore += scoreManager.get(n, getCurrentLevel());
	}

	/**
	 * Getter for the gravity value.
	 */
	private double getGravity() {
		return gravityManager.get(getCurrentLevel());
	}
}
