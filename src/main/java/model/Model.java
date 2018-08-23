package main.java.model;

import java.util.List;

public interface Model {
	
	void nuovoTetramino(List<Square> tetramino);
	
	Integer punteggioCurrent();
	
	void scritturaFile();
	
	void reset();
	
	
}
