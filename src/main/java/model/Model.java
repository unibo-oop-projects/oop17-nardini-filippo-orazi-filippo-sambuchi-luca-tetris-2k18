package main.java.model;

import java.util.List;

public interface Model {
	
	void newTetramino(Tetromino t);
	
	Integer scoreCurrent();
	
	void scritturaFile();
	
	void reset();
	
	void moveDown();
	
	void moveLeft();
	
	void moveRight();
	
	void eliminazioneRiga(int numero);
	
	void gameOver();
	
	void controlloPezzoFuori();
}
