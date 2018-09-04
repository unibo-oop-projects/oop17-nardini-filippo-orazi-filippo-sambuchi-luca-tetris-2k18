package main.java.model.queue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TetrisQueue {
	
	private Queue<Shape> queue;
	private Supplier<Shape> supplier;

	public TetrisQueue(final Supplier<Shape> supplier, final int size) {
		this.supplier = supplier;	
		this.queue = new LinkedList<>(Stream.of(this.supplier.get())
			.limit(size)
			.collect(Collectors.toList()));
		/*for version:
		
		this.queue = new LinkedList<>();
		for (int i = 0; i < size; i++) {
			this.queue.add(this.supplier.get());
		}*/
	}
	
	public List<Shape> getQueue() {
		return new ArrayList<>(queue);
	}
	
	public Shape getNext() {
		this.queue.add(this.supplier.get());
		return this.queue.poll();
	}
	
	public static void main() {
		@SuppressWarnings("unused")
		TetrisQueue q = new TetrisQueue(new Supplier<Shape>() {

			private List<Shape> shapes = Arrays.asList(Shape.values());
			private long seed = 543532;
			private Iterator<Shape> random = new Random(seed)
					.ints(0, Shape.values().length)
					.mapToObj(shapes::get)
					.iterator();
			
			@Override
			public Shape get() {
				return random.next();
			}
		}, 3);
	}
}
