package main.java.model;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.function.Function;

public class ScoreManagerImpl implements ScoreManager {
	
	private int lines;
	private int currentScore;
	private final Map<Integer, Integer> points;	

	public ScoreManagerImpl(List<Integer> pointsList) throws IllegalArgumentException {
		if (pointsList.size() != 4) {
			throw new IllegalArgumentException("pointsList size must be 4");
		} else {
			this.lines = 0;
			this.currentScore = 0;
			this.points = pointsList.stream()
					.collect(Collectors.toMap((i) -> pointsList.indexOf(i) + 1,
							Function.identity()));
		}
	}

	@Override
	public void addLines(int n, int level) {
		this.lines += n;
		this.currentScore += points.get(n) * (level + 1);
	}

	@Override
	public int getScore() {
		return this.currentScore;
	}

	@Override
	public int getLines() {
		return this.lines;
	}
}
