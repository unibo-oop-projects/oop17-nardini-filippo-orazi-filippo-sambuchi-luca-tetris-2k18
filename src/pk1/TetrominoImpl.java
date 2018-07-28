package pk1;

import java.util.ArrayList;
import java.util.List;


public class TetrominoImpl implements Tetromino {
	private Pair center;
	private List<Directions> tetrom;
	
	@Override
	public void rotateLeft() {
		// TODO Auto-generated method stub

	}

	@Override
	public void rotateRigth() {
		// TODO Auto-generated method stub

	}

	@Override
	public List<Pair> getCoordinate() {
		List<Pair> l=new ArrayList<>();
		for(Directions D: tetrom) {
			l.add(D.compute(center));
		}
		l.add(center);
		return l;
	}

}
