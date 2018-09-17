package main.java.view;

import javafx.scene.paint.Color;
import main.java.model.SquareColor;

public interface ColorMapper {

	Color map(SquareColor c);
}
