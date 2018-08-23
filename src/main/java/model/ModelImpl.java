package main.java.model;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

public class ModelImpl implements Model{

	private List<Square> matrix; 
	private List<Square> tetramino;
	private Integer punteggio;
	private String path;
	
	public ModelImpl(String fileName) {
		tetramino=new ArrayList<>();
		matrix=new ArrayList<>();
		this.path=fileName;
	}
	
	@Override
	public Integer punteggioCurrent() {
		return this.punteggio;
	}

	@Override
	public void scritturaFile() {
		File f=new File(path);
		try(BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(f),"UTF-16"))){
			
			//bw.append(String.valueOf(nome_giocatore));
			bw.newLine();
			bw.append(String.valueOf(punteggio));
			bw.newLine();
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void reset() {
		this.matrix.clear();
		this.tetramino.clear();
		
	}

	public void nuovoTetramino(List<Square> tetramino) {
		
		this.tetramino.clear();
		this.tetramino.addAll(tetramino);//Ogni volta che arriva un nuovo tetramino
		
	}
	
}
