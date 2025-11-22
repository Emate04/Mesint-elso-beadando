package hu.uni.miskolc.ai.searchalgorithms.algorithm;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;

import hu.uni.miskolc.ai.searchalgorithms.model.Graph;
import hu.uni.miskolc.ai.searchalgorithms.model.Node;
import hu.uni.miskolc.ai.searchalgorithms.model.Path;

public class BreadthFirstSearch extends GraphSearch {

	public BreadthFirstSearch() {
		super();
	}

	@Override
	public Path search(Graph graph, Node start, Node goal) {
		Comparator<Path> comparator = Comparator.comparing(p -> p.getLast().getName());

		Deque<Path> stack = new ArrayDeque<>();
		stack.push(new Path(start));

		while (!stack.isEmpty()) {
			Path currentPath = stack.pop();
			Node lastNode = currentPath.getLast();

			if (lastNode.equals(goal))
				return currentPath;

			List<Path> extendedPaths = new ArrayList<>();
			for (var neighbor : lastNode.getNeighbors()) {
				if (currentPath.getNodes().stream().anyMatch(n -> n.equals(neighbor))) {
					continue;
				}
				Path newPath = new Path(new ArrayList<>(currentPath.getNodes()));
				newPath.addNode(neighbor);
				extendedPaths.add(newPath);
			}

			// extendedPaths.sort(comparator.reversed());
			extendedPaths.forEach(stack::offer);
		}

		return null;
	}

}
