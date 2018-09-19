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
import java.util.Comparator;
import java.util.List;




public class FileScoreboard {

	private final static String PATH = System.getProperty("user.home")+System.getProperty("file.separator")+"scoreboard.txt";
	private List<Record> list ;
	private final static int NUMBEROFROWS = 10;
	private final File f;
	
	public FileScoreboard() {
		f = new File(PATH);
		list = new ArrayList<Record>(Collections.emptyList());
		readFile();
	}
	
	public void writeFile(String namePlayer , Integer score) {
		
		if(list.size() >= NUMBEROFROWS) {
			list.remove(list.size()-1);
			list.add(new Record(namePlayer , score));
			list.sort((a,b) -> b.getScore()-a.getScore());
		}
		try(BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(f),"UTF-8"))){
			for(Record r : list) {
				bw.write(r.getName());
				bw.newLine();
				bw.write(String.valueOf(r.getScore()));
				bw.newLine();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	
	public List<Record> listCurrent(){
		System.out.println(list.toString());
		return list;
	}
	
	private void readFile(){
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
