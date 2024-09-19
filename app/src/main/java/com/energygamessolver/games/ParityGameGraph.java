/*
 * ParityGameGraph
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/19/24.
 */

package com.energygamessolver.games;

import com.energygamessolver.Player;
import com.energygamessolver.games.graphs.VertexLabelledGameGraph;
import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import static com.utils.GraphsUtils.getOptimizedParityValues;
import static com.utils.GraphsUtils.getUniqueValues;

public class ParityGameGraph extends VertexLabelledGameGraph<Integer, Integer> {
    public ParityGameGraph() {
        super();
    }

    public ParityGameGraph(ParityGameGraph graph) {
        super(graph);
    }

    public ParityGameGraph(HashSet<Integer> vertices,
                           HashMap<Integer, Integer> vertexLabels,
                           HashMap<Integer, Player> ownership) {
        super(vertices, vertexLabels, ownership);
    }

    public ParityGameGraph(HashSet<Integer> vertices,
                           HashMap<Integer, Integer> vertexLabels,
                           HashMap<Integer, HashSet<Integer>> outgoingEdges,
                           HashMap<Integer, HashSet<Integer>> incomingEdges,
                           HashMap<Integer, Player> ownership) {
        super(vertices, vertexLabels, outgoingEdges, incomingEdges, ownership);
    }

    public ParityGameGraph(HashSet<Integer> vertices,
                           HashMap<Integer, Integer> vertexLabels,
                           ArrayList<Pair<Integer, Integer>> edges,
                           HashMap<Integer, Player> ownership) {
        super(vertices, vertexLabels, edges, ownership);
    }

    public Integer getPriority(Integer vertex) {
        return super.getVertexLabel(vertex);
    }

    public void setPriority(Integer vertex, Integer priority) {
        super.setVertexLabel(vertex, priority);
    }

    public Integer getMaximumPriority() {
        return super.getMaximumVertexLabel();
    }

    public void reduceParity() {
        HashMap<Integer, Integer> priorities = this.getVertexLabels();
        ArrayList<Integer> parityValues = getUniqueValues(priorities);
        HashMap<Integer, Integer> optimizedValues = getOptimizedParityValues(parityValues);
        priorities.replaceAll((v, w) -> optimizedValues.get(priorities.get(v)));
    }

}
