package main.java.view;

import java.awt.Toolkit;

public enum Dimensions {

	WIDTH(Toolkit.getDefaultToolkit().getScreenSize().getWidth()/1.5) ,
	HEIGHT(Toolkit.getDefaultToolkit().getScreenSize().getHeight()/1.25);
	
	private double value;
	private Dimensions(double value) {
		this.value = value;
	}
	
	public double getValue() {
		return this.value;
	}
}
