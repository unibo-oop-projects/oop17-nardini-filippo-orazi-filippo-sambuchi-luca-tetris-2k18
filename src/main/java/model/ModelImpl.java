package main.java.model;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

public class ModelImpl implements Model{

	private List<Square> matrix; //Inserisci solo i pezzi gia arrivati,quindi inizialmente e vuoto
	private List<Square> tetramino;
	private Integer punteggio;
	private String path;
	
	
	public ModelImpl(String fileName) {
		tetramino=new ArrayList<>();
		matrix=new ArrayList<>();
		this.path=fileName;
	}
	
	@Override
	public Integer scoreCurrent() {
		return this.punteggio;
	}

	public moveDown() {
		
	}
	@Override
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
		
	}

	

	public void nuovoTetramino(List<Square> tetramino) {
		
		this.tetramino=tetramino;
		
		
	}

	@Override
	public void eliminazioneRiga(int numero) {
		for(Square s: matrix) {
			if(s.getX()==numero) {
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
}
