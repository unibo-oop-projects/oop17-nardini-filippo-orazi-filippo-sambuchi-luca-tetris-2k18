package main.java.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import com.sun.prism.paint.Color;

import main.java.model.FileScoreboard;
import main.java.model.Record;
import main.java.model.Square;
import main.java.model.SquareColor;
import main.java.model.TetrisImpl;
import main.java.model.TetrominoImpl;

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
		
		@org.junit.Test
	    public void testfileScoreboard() {
	        // Test su creazione discrete
			final FileScoreboard fs = new FileScoreboard();
			assertEquals(fs.listCurrent(), Collections.EMPTY_LIST);
			fs.writeFile("Giovanni", 10);
			fs.writeFile("Luca", 20);
			assertEquals(fs.listCurrent(), Arrays.asList(new Record("Giovanni", 10),new Record("Luca", 20)));
			
	    }	
		
		@org.junit.Test
	    public void testMoveAndRotate() {
			final TetrisImpl t = new TetrisImpl(10, 20);
			final Tetromino t = new TetrominoImpl();
			final List<Square> tetromino = new ArrayList<>(Arrays.asList(new Square(4, 0, SquareColor.AZURE) , new Square(5, 0, SquareColor.AZURE) , new Square(6, 0, SquareColor.AZURE) , new Square(7, 0, SquareColor.AZURE))); //pezzo 'I'
			
		}

	

}
