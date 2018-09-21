package main.java.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import com.google.common.collect.ImmutableMap;

import main.java.model.Tetromino.Direction;
import main.java.model.Tetromino.RotationSense;
import main.java.model.queue.AutofillableQueue;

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
	private final CollisionManager collisionManager;
	private final List<Input> inputs;
	private final List<GameEvent> events;
	private double accumulator;
	private boolean softDrop;
	private int lines;
	private int currentScore;
	private List<Square> board = new ArrayList<>(); //Inserisci solo i pezzi gia arrivati,quindi inizialmente e vuoto
	private Tetromino current ;
	private boolean gameOver;
	private Shape shapeHold;
	private int height;
	private int width;
	private final AutofillableQueue<Shape> queue;
	private boolean checkHold = false;
	private TetrominoGenerator generator;
	private final static double GRAVITY_K = 1.50;
	private final static int LINES_TO_LVL_UP = 6;
	private final static double EXP_GROW = 4.0 / 3;
	
	/**
	 * Class constructor.
	 */	
	public TetrisImpl(int width, int height) {
		
		this.generator = new TetrominoGenerator(width);
		this.gameOver=false;
		
		this.height = height;
		this.width = width;
		this.collisionManager = new CollisionManagerImpl();
		this.scoreManager = new ScoreManager() {

			private final Map<Integer, Integer> points =
					new ImmutableMap.Builder<Integer, Integer>()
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
		this.levelManager = lines -> lines / LINES_TO_LVL_UP + 1;
		this.gravityManager = level -> GRAVITY_K * Math.pow(EXP_GROW, level - 1);
		this.inputManager = new InputManager<Controllable>() {

			private final Map<Input, Consumer<Controllable>> inputs =
					new ImmutableMap.Builder<Input, Consumer<Controllable>>()
					.put(Input.MOVE_LEFT, t -> t.move(Direction.LEFT))
					.put(Input.MOVE_RIGHT, t -> t.move(Direction.RIGHT))
					.put(Input.ROTATE_CW, t -> t.rotate(RotationSense.CLOCKWISE))
					.put(Input.ROTATE_CCW, t -> t.rotate(RotationSense.COUNTERCLOCKWISE))
					.put(Input.SOFT_DROP_ON, t -> t.setSoftDrop(true))
					.put(Input.SOFT_DROP_OFF, t -> t.setSoftDrop(false))
					.put(Input.HOLD, t -> t.hold())
					.build();
			
			@Override
			public Consumer<Controllable> resolve(Input i) {
				return inputs.get(i);
			}
			
		};
		this.queue = new AutofillableQueue<>(new Supplier<Shape>() {
			
			private final List<Shape> shapes = Arrays.asList(Shape.values());
			private final Random rng = new Random();
			@Override
			public Shape get() {
				Shape s = shapes.get(rng.nextInt(shapes.size()));
				System.out.println(s.name());
				return s;
			}
		}, 1);
		this.events = new ArrayList<>();
		this.inputs = new ArrayList<>();
		this.board = new ArrayList<>();
		this.accumulator = 0;
		this.softDrop = false;
		this.shapeHold = null;
		getTetromino();
		current.getAllSquares().forEach(t -> {
			System.out.println(t.getCoords().getX() + " " + t.getCoords().getY());
		});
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
	
	public void setTetrominoCurrent(Shape s) {
		this.current = generator.newTetromino(s);
	}

	/**
	 * Getter for the board.
	 */
	@Override
	public List<Square> getBoard() {
		List<Square> t = new ArrayList<>(board);
		t.addAll(current.getAllSquares());
		return t;
	}
	
	public List<Square> getAnchoredPieces(){
		return Collections.unmodifiableList(board);
	}
	
	/**
	 * Getter for the queue.
	 */
	@Override
	public List<Shape> getNext() {
		return this.queue.getQueue();
	}

	/**
	 * Getter for the held tetromino.
	 */
	@Override
	public Optional<Shape> getHold() {
		return Optional.ofNullable(shapeHold);
	}
	
	public List<GameEvent> getEvents() {
		List<GameEvent> events = new ArrayList<>(this.events);
		this.events.clear();
		return events;
	}
	
	/**
	 * Sends the input to the game.
	 */
	public void sendInput(List<Input> inputs) {
		this.inputs.addAll(inputs);
	}

	/**
	 * Function that updates the state of the game.
	 * @param time	time elapsed
	 */
	@Override
	public void update(double time) {
		this.accumulator += time;
		this.resolveInput();
		
		double p;
		while(accumulator > (p = (getPeriod() * getMultiplier()))) {
			System.out.println(p);
			this.accumulator -= p;
			this.move(Direction.DOWN);
			
		}
	}
	
	/**
	 * Rotates the current tetromino in the given rotation sense.
	 */
	@Override
	public void rotate(RotationSense r) {
		Tetromino temp = current.clone();
		temp.rotate(r);
		if (!(collisionManager.check(board, temp, height) || isOutOfBounds(temp.getAllSquares()))) {
			events.add(GameEvent.ROTATE);
			current.rotate(r);
		}

		
	}
	
	/**
	 * Moves the current tetromino in the given direction.
	 */
	@Override
	public void move(Direction d) {
		Tetromino temp = current.clone();
		temp.move(d);
		if(d != Direction.DOWN) {
			events.add(GameEvent.MOVE);	
		}
		if(collisionManager.check(board, temp , height) && (d == Direction.DOWN)) {
			anchor();
		}
		else if(!(isOutOfBounds(temp.getAllSquares()) || collisionManager.check(board, temp , height)) ) {
			current.move(d);
		}	
	}
	
	private void anchor() {
		board.addAll(current.getAllSquares());/*Ancoro il pezzo*/
		lineElimination(checkEliminationLine());
		getTetromino();
	}
	
	
	private void getTetromino() {
		this.current = generator.newTetromino(queue.getNext());
		checkHold = false;
		if(collisionManager.check(board, current , height)) {
			gameOver=true;
		}
	}
	
	private boolean isOutOfBounds(List<Square> app) {
		return app.stream()
				.filter(y -> y.getCoords().getY() >= height|| y.getCoords().getX() < 0 || y.getCoords().getX() >= width || y.getCoords().getY() < 0)
				.count() > 0;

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
		return 1000 / gravityManager.get(getCurrentLevel()); 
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
		this.inputs.clear();
	}

	@Override
	public boolean isGameOver() {
		return this.gameOver;
	}

	
	public void lineElimination(List<Integer> list) {
		if(!list.isEmpty()) {
			board.removeAll( board.stream().filter(b -> list.contains(b.getCoords().getY()))
					         .collect(Collectors.toList()));
			events.add(list.size() == 4 ? GameEvent.TETRIS : GameEvent.LINE_CLEAR);
			shiftLines(list);
			lines += list.size();
		}		
	}
	
	/*ritorna  le linee da eliminare*/
	private List<Integer> checkEliminationLine() {
		List<Integer> list = new ArrayList<>();
		Map<Integer , Integer> map = fillingMap();/*creo una map che ha come key il numero della riga e come values il numero di celle occupate in quella riga*/

		map.entrySet().forEach(e -> {
			if(e.getValue() == width) {
				list.add(e.getKey());
			}
		});
		if(list.size() > 0) {
			addPoints(list.size());
		}
		return list;
		
	}
	
	
	private Map<Integer , Integer> fillingMap(){
		Map<Integer , Integer> map = new HashMap<>();
		Integer numberOfSquare = 1;/*per eliminare una riga devo avere "width" celle occupate in quella riga, numberSquare � quel numero*/

		for(int i = 0 ; i < board.size() ; i++) {
			numberOfSquare = 1;
			if( map.containsKey(board.get(i).getCoords().getY())) {
				numberOfSquare = map.get(board.get(i).getCoords().getY())+1;
			}
			map.put(board.get(i).getCoords().getY() , numberOfSquare);
		}
		return map;
	}
	
	private void shiftLines(List<Integer> lines) {
		lines.stream()
		.sorted((a, b) -> a - b)
		.forEach((l) -> {
			this.board.stream()
			.filter(s -> s.getCoords().getY() < l)
			.forEach(s -> s.setCoords(new Point2D(s.getCoords().getX(), s.getCoords().getY() + 1)));
		});
	}
	
	public void hold() {
		if(!checkHold) {
			checkHold = true;
			if(shapeHold == null) {
				shapeHold = current.getShape();
				this.getTetromino();
			}
			else {
				swap();
			}
			
		}
	}
	
	private void swap() {
		Shape temp ;
		
		temp = shapeHold;
		shapeHold = current.getShape();
		setTetrominoCurrent(temp);
	}
}
