package main.java.model;

import java.io.BufferedWriter;
import static main.java.model.Tetromino.Direction.*;
import static main.java.model.Tetromino.RotationSense.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

import main.java.model.Tetromino.Direction;
import main.java.model.Tetromino.RotationSense;
import main.java.model.queue.AutofillableQueue;

public class ModelImpl implements Model{

	private List<Square> matrix; //Inserisci solo i pezzi gia arrivati,quindi inizialmente e vuoto
	private Tetromino t;
	private Integer punteggio;
	private String path;
	private List<Square> tetramino;
	private boolean gameOver;
<<<<<<< HEAD
	private int height;
	private int width;
	private AutofillableQueue<Shape> queue;
=======
	
>>>>>>> 3ce776d046a5cf483ec1167020c0917abe2ce5b5
	
	
	public ModelImpl(String fileName , Tetromino t, int height, int width) {
		
		matrix=new ArrayList<>();
		this.path=fileName;
		this.t=t;
		tetramino= t.getAllSquares();
		gameOver=false;
		if(checkTouch(tetramino)) {
			gameOver=true;
		}
		this.height = height;
		this.width = width;
		/*queue= new TetrisQueue(() -> Shape.I.get(), size);*/
	}
	
	@Override
	public Integer scoreCurrent() {
		return this.punteggio;
	}

	public void moveLeft() {
		if(this.move(LEFT)) {
			t.move(RIGHT);/*Nel caso in cui non puo andare a sinistra*/
		}
	}
	
	public void moveRight() {
		if(this.move(RIGHT)) {
			t.move(LEFT);/*Nel caso in cui non puo andare a destra*/
		}
	}
	
	public void moveDown() {
		if(this.move(DOWN)) {
<<<<<<< HEAD
			this.matrix.addAll(tetramino);/* Aggiungo il pezzo alla matrice se non puo andare più giù*/
=======
		
>>>>>>> 3ce776d046a5cf483ec1167020c0917abe2ce5b5
			/*tetramino.clear();*/
		
		}
	}
	
	@Override
	public void rotationClockWise() {
		if(this.rotation(CLOCKWISE)) {
			t.rotate(COUNTERCLOCKWISE);
		}
		
	}

	@Override
	public void rotationCounterClockWise() {
		if(this.rotation(COUNTERCLOCKWISE)) {
			t.rotate(CLOCKWISE);
		}
		
	}
	
	
	
	private boolean checkTouch(List<Square> app) {
		
//		for(int i=0;i<app.size();i++) {
//			if(matrix.contains(app.get(i))) {
//				return true;
//			}
//		}
//		return false;
		
		return app.stream().filter(y -> matrix.contains(y)).count() > 0;
	}
	
	
	private boolean isOutOfBounds(List<Square> app) {
		return app.stream().filter(y -> y.getCoords().getX() > height && y.getCoords().getY() > width).count() > 0;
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
	public boolean gameOver() {
		return this.gameOver;
	}

	private boolean rotation(RotationSense r) {
		List<Square> app = new ArrayList<>();
		boolean b = false;
		t.rotate(r);
		app = t.getAllSquares();
		b=checkTouch(app) || isOutOfBounds(app);
		if (!b) {
			tetramino=app;
		}
		return b;
		
	}
	
	private boolean move(Direction d) {
		
		Tetromino temp = t.clone();
		List<Square> app= new ArrayList<>();
		boolean b=false;
	/*	if(!isArrived) {*//*Nel caso in cui il pezzo ï¿½ arrivato ma viene fatto un nuovo move che non puo fare*/
			t.move(d);
			app=t.getAllSquares();
			b=checkTouch(app);
			
			
	/*	}*/
		return b;
	}
	
	
	

	
}
