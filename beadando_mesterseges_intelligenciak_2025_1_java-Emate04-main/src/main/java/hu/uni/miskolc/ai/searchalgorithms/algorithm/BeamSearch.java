package hu.uni.miskolc.ai.searchalgorithms.algorithm;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import hu.uni.miskolc.ai.searchalgorithms.model.Edge;
import hu.uni.miskolc.ai.searchalgorithms.model.Graph;
import hu.uni.miskolc.ai.searchalgorithms.model.Node;
import hu.uni.miskolc.ai.searchalgorithms.model.Path;

public class BeamSearch extends GraphSearch {

	private int beamWidth;

	public BeamSearch(int beamWidth) {
		super();
		this.beamWidth = beamWidth;
	}

	@Override
	public Path search(Graph graph, Node start, Node goal) {
		
		Comparator<Path> pathComparator = new Comparator<Path>() {
			@Override
			public int compare(Path p1, Path p2) {
				int heuristicCompare = Integer.compare(p1.getHeuristic(), p2.getHeuristic());
				if (heuristicCompare != 0) {
					return heuristicCompare;
				}
				return p1.toString().compareTo(p2.toString());
			}
		};

		List<Path> currentBeam = new ArrayList<>();
		currentBeam.add(new Path(start));

		while (!currentBeam.isEmpty()) {
			PriorityQueue<Path> nextLevelCandidates = new PriorityQueue<>(pathComparator);

			for (Path path : currentBeam) {
				Node lastNode = path.getLast();

				if (lastNode.equals(goal)) {
					return path;
				}

				for (Edge edge : lastNode.getEdges()) {
					Node neighbor = edge.getDestination();

					if (!path.getNodes().contains(neighbor)) {
						Path newPath = new Path(new ArrayList<>(path.getNodes()), path.getLength());
						newPath.addNode(neighbor, (int) edge.getWeight());
						nextLevelCandidates.add(newPath);
					}
				}
			}

			currentBeam.clear();
			int count = 0;
			while (count < this.beamWidth && !nextLevelCandidates.isEmpty()) {
				currentBeam.add(nextLevelCandidates.poll());
				count++;
			}
		}

		return null;
	}
}