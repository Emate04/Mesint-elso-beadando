package hu.uni.miskolc.ai.searchalgorithms.algorithm;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;
import hu.uni.miskolc.ai.searchalgorithms.model.Edge;
import hu.uni.miskolc.ai.searchalgorithms.model.Graph;
import hu.uni.miskolc.ai.searchalgorithms.model.Node;
import hu.uni.miskolc.ai.searchalgorithms.model.Path;

public class AStarSearch extends GraphSearch {

	public AStarSearch() {
		super();
	}

	@Override
	public Path search(Graph graph, Node start, Node goal) {
		
		Comparator<Path> pathComparator = new Comparator<Path>() {
			@Override
			public int compare(Path p1, Path p2) {
				int cost1 = p1.getLength() + p1.getHeuristic();
				int cost2 = p2.getLength() + p2.getHeuristic();

				int costCompare = Integer.compare(cost1, cost2);
				if (costCompare != 0) {
					return costCompare;
				}

				return p1.toString().compareTo(p2.toString());
			}
		};
		
		PriorityQueue<Path> openList = new PriorityQueue<>(pathComparator);
		openList.add(new Path(start));

		Set<Node> closedList = new HashSet<>();

		while (!openList.isEmpty()) {
			Path currentPath = openList.poll();
			Node lastNode = currentPath.getLast();

			if (lastNode.equals(goal)) {
				return currentPath;
			}

			if (closedList.contains(lastNode)) {
				continue;
			}
			closedList.add(lastNode);

			for (Edge edge : lastNode.getEdges()) {
				Node neighbor = edge.getDestination();

				if (!closedList.contains(neighbor)) {
					Path newPath = new Path(new ArrayList<>(currentPath.getNodes()), currentPath.getLength());
					newPath.addNode(neighbor, (int) edge.getWeight());
					openList.add(newPath);
				}
			}
		}

		return null;
	}
}