package main.java.model;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import javafx.scene.paint.Color;




public class TetrominoImpl implements Tetromino {
	private Point2D position;
	private final List<Point2D> tetrom;
	private final Color color;
	private int grid = 0;
	
	/*The inner representation of a Tetromino is based on a grid 
	 * where the four pieces are set. While the center represent 
	 * the real coordinates of the (0,0) point of the grid in the
	 * main matrix 
	 */
	TetrominoImpl(List<Point2D> pieces, Point2D position, Color color){
		tetrom = new ArrayList<Point2D>(pieces);
		this.position = new Point2D(position.getX(),position.getY());
		this.color = color;
		tetrom.forEach(p -> this.grid = Math.max(p.getX(),Math.max(p.getX(),grid)));
		this.grid++;
	}
	
	
	public List<Square> getAllSquares() {
		List<Square> l= new LinkedList<>();
		tetrom.forEach(s -> l.add(new Square((int)Math.round(s.getX()),(int)Math.round(s.getY()),this.color)));
		return l;
	}	
	
	
	public void move(Direction dir) {
		switch (dir) {
		case DOWN:
			position = new Point2D(position.getX(), position.getY()+1);
			break;
		case LEFT:
			position = new Point2D(position.getX()-1, position.getY());
			break;
		case RIGHT:
			position = new Point2D(position.getX()+1, position.getY());
			break;
		}
	}
	
	
	public void rotate(RotationSense rotSense) {
		switch (rotSense) {
		case CLOCKWISE:
			tetrom.stream().map(p->new Point2D((1-p.getY()-grid+2), p.getX()));
			break;
		case COUNTERCLOCKWISE:	// TODO
			for(int i=0;i<3;i++) {
				tetrom.stream().map(p->p = new Point2D((1-p.getY()-grid+2), p.getX()));
			}
		}
	}
	
	public Tetromino clone() {
		return new TetrominoImpl(tetrom, position, color);
	}
	


}
