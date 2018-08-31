package main.java.model.queue;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class TetrisQueue {
	
	private Queue<Shape> queue;
	private Supplier<Shape> supplier;

	public TetrisQueue(final Supplier<Shape> supplier, final int size) {
		this.supplier = supplier;	
		Stream.of(this.supplier.get())
			.limit(size)
			.forEach(this.queue::add);
//		for version:
//		
//		for (int i = 0; i < size; i++) {
//			this.queue.add(this.supplier.get());
//		}
	}
	
	public List<Shape> getQueue() {
		return new ArrayList<>(queue);
	}
	
	public Shape getNext() {
		this.queue.add(this.supplier.get());
		return this.queue.poll();
	}
}
