package main.java.model.queue;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.function.Supplier;

public class TetrisQueue {
	
	private Queue<Shape> queue;
	private Supplier<Shape> supplier;

	public TetrisQueue(final Supplier<Shape> supplier, final int size) {
		this.supplier = supplier;
		
		for (int i = 0; i < size; i++) {
			this.queue.add(this.supplier.get());
		}
	}
	
	public List<Shape> getQueue() {
		return new ArrayList<>(queue);
	}
	
	public Shape getNext() {
		this.queue.add(this.supplier.get());
		return this.queue.poll();
	}
	
	public static void main(String args[]) {
		TetrisQueue queue = new TetrisQueue(() -> Shape.I, 4);
	}
}
