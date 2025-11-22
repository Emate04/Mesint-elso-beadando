package hu.uni.miskolc.ai.searchalgorithms.algorithm;

import java.util.Comparator;
import java.util.Optional;
import hu.uni.miskolc.ai.searchalgorithms.model.Edge;
import hu.uni.miskolc.ai.searchalgorithms.model.Graph;
import hu.uni.miskolc.ai.searchalgorithms.model.Node;
import hu.uni.miskolc.ai.searchalgorithms.model.Path;

public class HillClimbingSearch extends GraphSearch {

	public HillClimbingSearch() {
		super();
	}

	@Override
	public Path search(Graph graph, Node start, Node goal) {
		Comparator<Edge> edgeComparator = new Comparator<Edge>() {
			@Override
			public int compare(Edge e1, Edge e2) {
				int heuristicCompare = Integer.compare(
						e1.getDestination().getHeuristic(), 
						e2.getDestination().getHeuristic()
				);
				if (heuristicCompare != 0) {
					return heuristicCompare;
				}
				return e1.getDestination().getName().compareTo(e2.getDestination().getName());
			}
		};
		
		Path currentPath = new Path(start);

		while (true) {
			Node lastNode = currentPath.getLast();

			if (lastNode.equals(goal)) {
				return currentPath;
			}

			Optional<Edge> bestEdgeOpt = lastNode.getEdges().stream()
					.filter(edge -> !currentPath.getNodes().contains(edge.getDestination()))
					.min(edgeComparator);

			if (bestEdgeOpt.isEmpty()) {
				return null; 
			}

			Edge bestEdge = bestEdgeOpt.get();
			currentPath.addNode(bestEdge.getDestination(), (int) bestEdge.getWeight());
		}
	}
}