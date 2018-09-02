package main.java.model;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

import main.java.model.Tetromino.Direction;

public class ModelImpl implements Model{

	private List<Square> matrix; //Inserisci solo i pezzi gia arrivati,quindi inizialmente e vuoto
	private Tetromino t;
	private Integer punteggio;
	private String path;
	private List<Square> tetramino;
	
	
	public ModelImpl(String fileName) {
		tetramino= new ArrayList<>();
		matrix=new ArrayList<>();
		this.path=fileName;
	}
	
	@Override
	public Integer scoreCurrent() {
		return this.punteggio;
	}

	public void moveLeft() {
		this.move(Direction.LEFT);
	}
	
	public void moveRight() {
		this.move(Direction.RIGHT);
	}
	
	public void moveDown() {
		if(this.move(Direction.DOWN)) {
			this.matrix.addAll(tetramino);/* Aggiungo il pezzo alla matrice se non puo andare più giù*/
		}
	}
	
	private boolean move(Direction d) {
		List<Square> app= new ArrayList<>();
		boolean b=false;
		t.move(d);
		app=t.getAllSquares();
		for(int i=0;i<app.size();i++) {
			if(matrix.contains(app.get(i))) {
				b=true;
			}
		}
		if(!b) {
			tetramino=app;
		}
		return b;
	}
	
	
	
	/*@Override
	public void scritturaFile() {
		File f=new File(path);
		try(BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(f),"UTF-16"))){
			
			//bw.append(String.valueOf(nome_giocatore));
			bw.append(" : ");
			bw.append(String.valueOf(punteggio));
			bw.newLine();
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}*/

	

	public void newTetramino(Tetromino t) {
		this.t=t;
		this.tetramino=t.getAllSquares();
	}

	
	@Override
	public void eliminazioneRiga(int numero) {
		for(Square s: matrix) {
			if(s.getCoords().getX()==numero) {
				matrix.remove(s);
			}
		}
		
	}
	
	@Override
	public void reset() {
		this.matrix.clear();
		this.tetramino.clear();
	}

	@Override
	public void gameOver() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void controlloPezzoFuori() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void scritturaFile() {
		// TODO Auto-generated method stub
		
	}
}
