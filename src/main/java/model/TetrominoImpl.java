package main.java.model;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;



public class TetrominoImpl implements Tetromino {
	private static List<Directions> lowcross = new ArrayList<Directions>(Arrays.asList(Directions.Up,Directions.Right,Directions.Down,Directions.Left));
	private static List<Directions> diagonal = new ArrayList<Directions>(Arrays.asList(Directions.UpRight,Directions.DownRight,Directions.DownLeft,Directions.UpLeft));
	private static List<Directions> highcross = new ArrayList<Directions>(Arrays.asList(Directions.FarUp,Directions.FarRight,Directions.FarDown,Directions.FarLeft));
	
	public static final int CLOCK = 1;
	public static final int COUNTER = -1;
	
	private Pair center;
	private List<Directions> tetrom;
	private List<Square> squares;/*Tutte le coordinate di quel tetramino*/
	
	
	public TetrominoImpl(List<Square> listSquare) {
		squares.addAll(listSquare);
	}
	
	public void move(Directions d) {
		for(Square s:squares) {
			s.setX(s.getX()+d.getX());
			s.setY(s.getY()+d.getY());
		}
	}
	
	public void rotateTetromino(int rotation) {
		tetrom.forEach(D -> D=rotateDirection(D,rotation));
	}

	@Override
	public List<Pair> getCoordinate() {
		List<Pair> l=new ArrayList<>();
		for(Directions D: tetrom) {
			l.add(D.compute(center));
		}
		l.add(center);
		return l;
	}
	
	private Directions rotateDirection(Directions old, int rotation) {
		if(lowcross.contains(old)) {
			return lowcross.get((lowcross.indexOf(old)+rotation)%4);
		}
		if(highcross.contains(old)) {
			return highcross.get((highcross.indexOf(old)+rotation)%4);
		}
		if(diagonal.contains(old)) {
			return diagonal.get((diagonal.indexOf(old)+rotation)%4);
		}
	}

}
