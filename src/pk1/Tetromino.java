package pk1;
import java.util.List;
public interface Tetromino {
	List<Pair> getCoordinate();
	void rotateLeft();
	void rotateRigth();
}
