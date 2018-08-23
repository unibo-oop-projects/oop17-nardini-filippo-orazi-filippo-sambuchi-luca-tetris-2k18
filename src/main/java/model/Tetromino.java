package main.java.model;
import java.util.List;
public interface Tetromino {
	
	List<Pair> getCoordinate();
	void rotateTetromino(int rotation);
	
	void move(Directions d );
}
