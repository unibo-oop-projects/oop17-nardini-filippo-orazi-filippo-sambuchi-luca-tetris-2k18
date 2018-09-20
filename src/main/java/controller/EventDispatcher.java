package main.java.controller;

import java.util.List;

import main.java.model.GameEvent;

@FunctionalInterface
public interface EventDispatcher {

	void dispatch(GameEvent e);
	
	default void dispatchAll(List<GameEvent> events) {
		events.forEach(this::dispatch);
	}
}
