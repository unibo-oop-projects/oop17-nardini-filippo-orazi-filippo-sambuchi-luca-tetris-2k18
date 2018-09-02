package main.java.model;


/**
 * Functional interface for a gravity manager.
 */
@FunctionalInterface
public interface GravityManager {

	/**
	 * Returns the gravity value of a given level. 
	 */
	int get(int level);
}
