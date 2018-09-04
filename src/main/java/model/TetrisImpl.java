package main.java.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.google.common.collect.ImmutableMap;

import main.java.model.Tetromino.Direction;
import main.java.model.Tetromino.RotationSense;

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
public class TetrisImpl implements Tetris, Controllable {
	
	private final ScoreManager scoreManager;
	private final LevelManager levelManager;
	private final GravityManager gravityManager;
	private final InputManager<Controllable> inputManager;
	private final List<Input> inputs;
	private final List<Square> board;
	private Tetromino current;
	private int lines;
	private int currentScore;
	private double accumulator;
	private boolean softDrop;
	
	/**
	 * Class constructor.
	 */
	public TetrisImpl() {
		this.scoreManager = new ScoreManager() {
			
			/*
			private final List<Integer> pointsList = Arrays.asList(40, 100, 300, 1200);
			private final Map<Integer, Integer> points = 
					pointsList.stream()
					.collect(Collectors.toMap((i) -> pointsList.indexOf(i) + 1,
							Function.identity()));
			*/
			private final Map<Integer, Integer> points = new ImmutableMap.Builder<Integer, Integer>()
					.put(1,40)
					.put(2, 100)
					.put(3, 300)
					.put(4, 1200)
					.build();
			
			@Override
			public int get(int n, int level) {
				return points.get(n) * (level + 1);
			}
		};
		this.levelManager = lines -> lines / 10 + 1;
		this.gravityManager = level -> 60/48;
		this.inputManager = new InputManager<Controllable>() {

			private final Map<Input, Consumer<Controllable>> inputs =
					new ImmutableMap.Builder<Input, Consumer<Controllable>>()
					.put(Input.MOVE_LEFT, t -> t.move(Direction.LEFT))
					.put(Input.MOVE_RIGHT, t -> t.move(Direction.RIGHT))
					.put(Input.ROTATE_CW, t -> t.rotate(RotationSense.CLOCKWISE))
					.put(Input.ROTATE_CCW, t -> t.rotate(RotationSense.COUNTERCLOCKWISE))
					.put(Input.SOFT_DROP_ON, t -> t.setSoftDrop(true))
					.put(Input.SOFT_DROP_OFF, t -> t.setSoftDrop(false))
					.build();
			
			@Override
			public Consumer<Controllable> resolve(Input i) {
				return inputs.get(i);
			}
			
		};
		this.inputs = new ArrayList<>();
		this.board = new ArrayList<>();
		this.accumulator = 0;
		this.softDrop = false;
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
	
	/**
	 * Sends the input to the game.
	 */
	public void sendInput(List<Input> inputs) {
		this.inputs.addAll(inputs);
	}

	/**
	 * Function that updates the state of the game.
	 * @param time
	 */
	@Override
	public void update(double time) {
		this.accumulator += time;
		this.resolveInput();
		double p;
		
		while(accumulator > (p = (getPeriod() * getMultiplier()))) {
			this.accumulator -= p;
			this.move(Direction.DOWN);
			
			/*
			 * Qui ci va la roba di sambu, in teoria dovrebbe essere una funzione sola
			 * tipo this.move(Direction.DOWN) che fa scatenare tutti gli eventi necessari
			 * come anchor, punti, e così via... In questo modo il codice rimane abbastanza
			 * pulito.
			 */
		}
	}
	
	/**
	 * Rotates the current tetromino in the given rotation sense.
	 */
	@Override
	public void rotate(RotationSense r) {
		// TODO Auto-generated method stub
		
	}
	
	/**
	 * Moves the current tetromino in the given direction.
	 */
	@Override
	public void move(Direction d) {
		// TODO Auto-generated method stub
		
	}

	/**
	 * Setter for the soft-drop mode.
	 */
	@Override
	public void setSoftDrop(boolean activated) {
		this.softDrop = activated;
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
	private double getPeriod() {
		return 1 / gravityManager.get(getCurrentLevel());
	}
	
	/**
	 * Getter for the time multiplier. The time multiplier is a modifier for
	 * the period of time needed to update the game. If softDrop value is true
	 * then the time multiplier will be 1/2.
	 */
	private double getMultiplier() {
		return softDrop ? 0.5 : 1;
	}
	
	/**
	 * Applies to the game all the input given.
	 */
	private void resolveInput() {
		this.inputManager.resolveAll(inputs, this);
	}
}
