package main.java.model;

import javafx.scene.paint.Color;

public class Square {
	
	private int x;
	private int y;
	private final Color color;
	
	public Square(int x, int y, Color color) {
		this.x = x;
		this.y = y;
		this.color = color;
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}
	

	public void setX(int x) {
		this.x = x;
	}

	public void setY(int y) {
		this.y = y;
	}

	public Color getColor() {
		return color;
	}
	
}
