package main.java.model;

import java.util.List;

import jdk.internal.util.xml.impl.Pair;


public enum Directions {
	Up(0,-1),
	UpRight(1,-1),
	UpLeft(-1,-1),
	Down(0, 1),
	Right(1,0),
	Left(-1,0),
	DownLeft(-1,1),
	DownRight(1,1),
	FarUp(0,-2),
	FarDown(0,2),
	FarLeft(-2,0),
	FarRight(2,0);
	
	/*private int orizontal,vertical;
	
	Directions(int orizontal,int vertical){
		this.orizontal=orizontal;
		this.vertical=vertical;
	}*/
	

	 private final Integer x;
	 private final Integer y;
	
	
	 private Directions ( final Integer x, final Integer y ){
	 this.x = x;
	 this.y=y;
	 }
	
	 public Integer getX (){
	 return this.x;
	 }
	
	 public Integer getY (){
		 return this.y;
	 }
	
	 
	/*public Pair compute(Pair center){
		return new Pair(center.getX()+orizontal, center.getY()+vertical);
	}*/
	
	
}
