package main.java.model;


/**
 * Functional interface for a gravity manager.
 */
@FunctionalInterface
public interface GravityManager {

	/**
	 * Returns the gravity value of a given level. 
	 */
	double get(int level);
}
