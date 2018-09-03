package main.java.model;

import main.java.model.Tetromino.Direction;
import main.java.model.Tetromino.RotationSense;

public interface Controllable {

	/**
	 * Rotates the current tetromino in the given rotation sense.
	 */
	void rotate(RotationSense r);
	
	/**
	 * Moves the current tetromino in the given direction.
	 */
	void move(Direction d);
	
	/**
	 * Setter for the soft-drop mode.
	 */
	void setSoftDrop(boolean activated);
}
