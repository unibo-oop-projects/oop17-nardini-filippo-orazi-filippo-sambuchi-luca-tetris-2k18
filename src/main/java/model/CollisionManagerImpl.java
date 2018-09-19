package main.java.model;

import java.util.ArrayList;
import java.util.List;

public class CollisionManagerImpl implements CollisionManager{
	
	private List<Square> temp= new ArrayList<>();
	private List<Square> board = new ArrayList<>();
	public CollisionManagerImpl() {
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public boolean check(List<Square> board, Tetromino t , int height) {
		this.board = board;
		temp = t.getAllSquares();
		return temp.stream()
			   .filter(y -> y.getCoords().getY() >= height || (containsSquare(y))).count() > 0;
	}
	
	private boolean containsSquare(Square s) {
		return board.stream()
				.filter(b -> b.getCoords().getX() == s.getCoords().getX() && b.getCoords().getY() == s.getCoords().getY())
				.count() > 0;
		
	}

}
