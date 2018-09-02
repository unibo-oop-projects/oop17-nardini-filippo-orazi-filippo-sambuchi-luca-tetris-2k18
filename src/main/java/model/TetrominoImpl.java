package main.java.model;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

import javafx.scene.paint.Color;

import java.awt.Point;



public class TetrominoImpl implements Tetromino {
	private Point position;
	private List<Point> tetrom;
	private Color color;
	private int grid = 0;
	
	/*The inner representation of a Tetromino is based on a grid 
	 * where the four pieces are set. While the center represent 
	 * the real coordinates of the (0,0) point of the grid in the
	 * main matrix 
	 */
	TetrominoImpl(List<Point> pieces, Point center, Color color){
		tetrom = new ArrayList<Point>(pieces);
		this.position = new Point(center);
		this.color = color;
		tetrom.forEach(p -> this.grid = Math.max((int)Math.round(p.getX()),Math.max((int)Math.round(p.getX()),grid)));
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
			position.setLocation(position.getX(), position.getY()+1);
			break;
		case LEFT:
			position.setLocation(position.getX()-1, position.getY());
			break;
		case RIGHT:
			position.setLocation(position.getX()+1, position.getY());
			break;
		}
	}
	
	
	public void rotate(RotationSense rotSense) {
		switch (rotSense) {
		case CLOCKWISE:
			tetrom.forEach(p->p.setLocation((1-p.getY()-grid+2), p.getX()));
			break;
		case COUNTERCLOCKWISE:					//@todo
			for(int i=0;i<3;i++) {
				tetrom.forEach(p->p.setLocation((1-p.getY()-grid+2), p.getX()));
			}
		}
	}
	
	


}
