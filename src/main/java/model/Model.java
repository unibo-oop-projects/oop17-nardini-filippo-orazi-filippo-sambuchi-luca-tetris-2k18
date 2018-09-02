package main.java.model;

import java.util.List;

public interface Model {
	
	Integer scoreCurrent();
	
	void scritturaFile();
	
	void reset();
	
	void moveDown();
	
	void moveLeft();
	
	void moveRight();
	
	void eliminazioneRiga(int numero);
	
	boolean gameOver();
	
	void controlloPezzoFuori();
}
