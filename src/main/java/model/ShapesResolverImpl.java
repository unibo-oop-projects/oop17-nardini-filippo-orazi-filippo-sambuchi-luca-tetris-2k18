package main.java.model;

import java.util.Map;

import com.google.common.collect.ImmutableMap;

import javafx.scene.paint.Color;

public class ShapesResolverImpl implements ShapesResolver {

	private final int middle;
	private final  Map<Shape, Tetromino> shapes;
			/* E cosi via: sta cosa del middle fa un po' schifo, è da risolvere
			 * in qualche modo.
			 *
			 * Tuttavia sogno di poter scrivere:
			.put(Shape.O, new TetrominoImpl.Builder()
								.point(middle, 2)
								.point(middle, 3)
								.point(middle + 1, 2)
								.point(middle + 1, 3)
								.color(Color.RED)
								.build())
			*/
	
	public ShapesResolverImpl(int width) {
		this.middle = width / 2;
		this.shapes = new ImmutableMap.Builder<Shape, Tetromino>()
				.put(Shape.I, new TetrominoImpl.Builder()
						.addPoint(new Point2D(middle, 2))
						.addPoint(new Point2D(middle, 3))
						.addPoint(new Point2D(middle, 4))
						.addPoint(new Point2D(middle, 5))
						.addColor(Color.RED)
						.build())
				.put(Shape.O, new TetrominoImpl.Builder()
						.addPoint(new Point2D(middle, 2))
						.addPoint(new Point2D(middle, 3))
						.addPoint(new Point2D(middle + 1, 2))
						.addPoint(new Point2D(middle + 1, 3))
						.addColor(Color.RED)
						.build())			
				.build();
	}
	
	public Tetromino resolve(Shape s) {
		return shapes.get(s);
	}
}
