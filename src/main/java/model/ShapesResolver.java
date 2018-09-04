package main.java.model;

@FunctionalInterface
interface ShapesResolver {
	public Tetromino resolve(Shape s);
}