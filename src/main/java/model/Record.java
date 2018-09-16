package main.java.model;

public class Record{
	private final int score;
	private final String name;
	
	public Record(String name ,int score){
		this.score = score;
		this.name = name;
	}

	public int getScore() {
		return score;
	}
	
	public String getName() {
		return name;
	}
	
}
