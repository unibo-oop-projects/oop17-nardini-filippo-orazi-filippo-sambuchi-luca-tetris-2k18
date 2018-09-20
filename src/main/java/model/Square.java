package main.java.model;

/**
 * Square is the class representing a filled cell in the game matrix.
 */
public class Square {
	
	private Point2D coords;
	private final SquareColor color;
	
	/**
	 * Class constructor.
	 * 
	 * @param x	x value of the point
	 * @param y y value of the point
	 * @param color	fill color of the square
	 */
	public Square(int x, int y, SquareColor color) {
		this.coords = new Point2D(x, y);
		this.color = color;
	}

	/**
	 * Getter for the coordinates.
	 */
	public Point2D getCoords() {
		return coords;
	}
	
	

	/**
	 * Setter for the coordinates.
	 */
	public void setCoords(Point2D coords) {
		this.coords = coords;
	}

	@Override
	public boolean equals(Object obj) {
		Square other = (Square) obj;
		if (color != other.color)
			return false;
		if (coords == null) {
			if (other.coords != null)
				return false;
		} else if (!coords.equals(other.coords))
			return false;
		return true;
	}

	/**
	 * Getter for the color.
	 */
	public SquareColor getColor() {
		return color;
	}
	
	public String toString() {
		return this.coords.getX() + "," + this.coords.getY();
	}
}
