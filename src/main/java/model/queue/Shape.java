package main.java.model.queue;

import java.util.HashMap;
import java.util.Map;

import main.java.model.Tetromino;
import main.java.model.TetrominoImpl;

public enum Shape {
	I,
	L,
	J,
	O,
	S,
	Z,
	T;
	
	private static final Map<Shape, Tetromino> SHAPES;
	
	static {
		SHAPES = new HashMap<>();
		SHAPES.put(Shape.I, new TetrominoImpl());
		SHAPES.put(Shape.L, new TetrominoImpl());
		SHAPES.put(Shape.J, new TetrominoImpl());
		SHAPES.put(Shape.O, new TetrominoImpl());
		SHAPES.put(Shape.S, new TetrominoImpl());
		SHAPES.put(Shape.Z, new TetrominoImpl());
		SHAPES.put(Shape.T, new TetrominoImpl());

//		Io farei cosi: mi sembra molto leggibile sia la creazione
//		che lo spostamento dei tetramini. Non guardare le coordinate
//		che le ho messe male.
// 
// 		SHAPES.put(Shape.I, new TetrominoImpl(new Square(0,0), new Square(1,0), new Square(2,0), new Square(3,0));
//		SHAPES.put(Shape.L, new TetrominoImpl(new Square(0,0), new Square(1,0), new Square(2,0), new Square(0,1)));
//		SHAPES.put(Shape.J, new TetrominoImpl(new Square(0,0), new Square(1,0), new Square(2,0), new Square(2,1)));
//		SHAPES.put(Shape.O, new TetrominoImpl(new Square(0,0), new Square(1,0), new Square(1,1), new Square(0,1)));
//		SHAPES.put(Shape.S, new TetrominoImpl(new Square(1,0), new Square(2,0), new Square(0,0), new Square(0,1)));
//		SHAPES.put(Shape.Z, new TetrominoImpl(new Square(0,0), new Square(1,0), new Square(1,1), new Square(2,1)));
//		SHAPES.put(Shape.T, new TetrominoImpl(new Square(0,0), new Square(1,0), new Square(2,0), new Square(1,1)));

	}
	
	public Tetromino getTetromino() {
		return SHAPES.get(this);
	}
	
}
