package main.java.model;
import java.util.List;


public interface Tetromino {
	enum RotationSense{
		CLOCKWISE,
		COUNTERCLOCKWISE;
	}
	enum Direction{
		RIGHT, LEFT, DOWN , UP;
	}
	
	/*Returns all the squares that make up the Tetromino
	 * as a List.
	 * @return	the components of a Tetromino as a List of Squares
	 */
	List<Square> getAllSquares();
	
	/*Changes the position of the Tetromino according to the dir parameter
	 * doesn't check the consistency of the results
	 * @param	dir	direction in which the Tetromino is suppose to move
	 */
	void move(Direction d);
	
	/*Rotates the Tetromino in the specified sense
	 * @param	rotSense	Rotation sense in which the Tetromino as 
	 * 						to rotate
	 */
	void rotate(RotationSense rotSense);
	
}
