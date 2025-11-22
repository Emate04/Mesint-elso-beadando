package hu.uni.miskolc.ai.searchalgorithms.algorithm;

import hu.uni.miskolc.ai.searchalgorithms.model.Graph;
import hu.uni.miskolc.ai.searchalgorithms.model.Node;
import hu.uni.miskolc.ai.searchalgorithms.model.Path;

public abstract class GraphSearch {

	protected GraphSearch() {

	}

	public Path search(Graph graph, String start, String goal) {
		return this.search(graph, graph.getNode(start), graph.getNode(goal));
	}

	public abstract Path search(Graph graph, Node start, Node goal);
}
