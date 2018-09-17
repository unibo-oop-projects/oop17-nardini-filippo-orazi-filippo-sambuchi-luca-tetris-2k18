package main.java.model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;




public class FileScoreboard {

	private final static String PATH = "src/main/resource/file/scoreboard.txt";
	private List<Record> list ;
	private final static int NUMBEROFROWS = 10;
	
	public FileScoreboard() {
		list = new ArrayList<Record>(Collections.emptyList());
		readFile();
		
	}
	
	public void writeFile(String namePlayer , Integer score) {
		File f = new File(PATH);
		list.add(new Record(namePlayer , score));
		if(list.size() >= NUMBEROFROWS) {
			list.remove(list.size());
		}
		try(BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(f),"UTF-8"))){
			for(Record r : list) {
				bw.write(r.getName());
				bw.newLine();
				bw.write(r.getScore());
				bw.newLine();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	
	public List<Record> listCurrent(){
		return list;
	}
	
	private void readFile(){
		File f = new File(PATH);
		String name;
		String score;
		
		try(BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(f)))){
			
			while((name = br.readLine()) != null) {
				System.out.println(name);
				if((score = br.readLine()) != null) {
					System.out.println(score);
					list.add(new Record(name, Integer.parseInt(score)));
				}
				
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("s");
		}
		
		
	}
	
}
