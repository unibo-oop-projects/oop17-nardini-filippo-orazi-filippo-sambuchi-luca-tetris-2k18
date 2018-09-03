package main.java.model;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class InputManagerImpl<T> implements InputManager<T> {

	private final Map<Input, Consumer<T>> inputs;
	
	public InputManagerImpl(Map<Input, Consumer<T>> inputs) {
		this.inputs = inputs;
	}
	
	@Override
	public Consumer<T> resolve(Input i) {
		return inputs.get(i);
	}
}
