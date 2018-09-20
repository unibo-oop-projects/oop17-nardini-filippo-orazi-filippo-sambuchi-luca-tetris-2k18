package main.java.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import main.java.model.Shape;
import main.java.model.Square;
import main.java.model.SquareColor;
import main.java.model.TetrisImpl;
import static main.java.model.Tetromino.Direction.*;
import static org.junit.Assert.*;

public class TestSambu {
		
	/*	// funzionalità a fini interni, che estrae tempi e valori da un trace
		private <X> Pair<List<Integer>,List<X>> traceToPairs(Trace<X> t){
			Iterator<Event<X>> it = t.iterator();
			List<Integer> times = new ArrayList<>();
			List<X> values = new ArrayList<>();
			while (it.hasNext()) {
				Event<X> e = it.next();
				times.add(e.getTime());
				values.add(e.getValue());
			}
			return new Pair<>(times,values);
		} */
		
	/*	@org.junit.Test
	    public void testfileScoreboard() {
	        // Test su fileScoreboard
			final FileScoreboard fs = new FileScoreboard();
			/*assertEquals(fs.listCurrent(), Collections.EMPTY_LIST);*/
			
			/*fs.writeFile("Giovanni", 10);
			fs.writeFile("Luca", 20);*/
			/*System.out.println(fs.listCurrent().get(0).getName()) , "a");
			assertEquals(fs.listCurrent(), Arrays.asList(new Record("a", 1),new Record("a", 1)));
			
	    }*/	
		
		@org.junit.Test
	    public void testCheckTouchMove() {
			final TetrisImpl t = new TetrisImpl(10, 20);
			/*final Tetromino t = new TetrominoImpl();*/
			
			
	    /*	List<Square> tetromino = new ArrayList<>(); 
	    	List<Square> app = new ArrayList<>();

			app = t.getCurrentTetromino().getAllSquares();*/
			t.setTetrominoCurrent(Shape.I);
			System.out.println(t.getCurrentTetromino().getAllSquares() + "");
			assertEquals(t.getCurrentTetromino().getAllSquares(), Arrays.asList(new Square(3, 0, SquareColor.AZURE),new Square(4, 0, SquareColor.AZURE), new Square(5, 0, SquareColor.AZURE) , new Square(6, 0, SquareColor.AZURE) ));
			/*t.move(RIGHT);
			assertEquals(fs.listCurrent(), Arrays.asList(new Record("a", 1),new Record("a", 1)));
			System.out.println(t.getCurrentTetromino().getAllSquares());
			
			System.out.println(t.getCurrentTetromino().getAllSquares());
			t.move(DOWN);
			System.out.println(t.getCurrentTetromino().getAllSquares());*/
			/*assertEquals(t.getCurrentTetromino().getAllSquares(), Arrays.asList());*/
		}

	

}
