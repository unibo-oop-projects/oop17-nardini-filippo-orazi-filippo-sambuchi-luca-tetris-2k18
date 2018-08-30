package main.java.model;

import java.util.List;

public interface Model {
	
	void nuovoTetramino(List<Square> tetramino);
	
	Integer scoreCurrent();
	
	void scritturaFile();
	
	void reset();
	
	
	void eliminazioneRiga(int numero);
	
	void gameOver();
	void controlloPezzoFuori();
}
