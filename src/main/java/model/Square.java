package main.java.model;

import javafx.scene.paint.Color;

public class Square {
	
	private Point2D coords;
	private final Color color;
	
	public Square(int x, int y, Color color) {
		this.coords = new Point2D(x, y);
		this.color = color;
	}

	public Point2D getCoords() {
		return coords;
	}

	public void setCoords(Point2D coords) {
		this.coords = coords;
	}

	public Color getColor() {
		return color;
	}
	
}
