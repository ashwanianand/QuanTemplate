/*
 * EnergyParityGameGraph
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/19/24.
 */

package com.energygamessolver.games;

import com.energygamessolver.Player;
import com.energygamessolver.games.graphs.MultiLabel;
import com.energygamessolver.games.graphs.OneDimensionalLabelledGameGraph;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

import static com.utils.GraphsUtils.getOptimizedParityValues;
import static com.utils.GraphsUtils.getUniqueValues;

public class EnergyParityGameGraph extends OneDimensionalLabelledGameGraph<Integer, Integer> {

    public EnergyParityGameGraph() {
        super();
    }

    public EnergyParityGameGraph(EnergyParityGameGraph graph) {
        super(graph);
    }

    public EnergyParityGameGraph(HashSet<Integer> vertices,
                                 HashMap<Integer, Integer> parity,
                                 HashMap<Integer, HashMap<Integer, Integer>> outgoingEdges,
                                 HashMap<Integer, HashMap<Integer, Integer>> incomingEdges,
                                 HashMap<Integer, Player> ownership) {
        super(vertices, parity, outgoingEdges, incomingEdges, ownership);
    }

    public EnergyParityGameGraph(HashSet<Integer> vertices,
                                 HashMap<Integer, Integer> parity,
                                 HashMap<Integer, Player> ownership) {
        super(vertices, parity, ownership);
    }

    public EnergyParityGameGraph(HashSet<Integer> vertices,
                                 HashMap<Integer, Integer> parity,
                                 HashMap<Integer, Player> ownership,
                                 ArrayList<Triplet<Integer, Integer, Integer>> edges) {
        super(vertices, parity, edges, ownership);
    }

    public void addVertex(Integer vertex, Integer parity, Player owner) {
        super.addVertex(vertex, new MultiLabel<>(parity), owner);
    }

    public void addEdge(Integer source, Integer target, Integer energy) {
        super.addEdge(source, target, new MultiLabel<>(energy));
    }

    public Integer getParity(Integer vertex) {
        return super.getVertexLabel(vertex).getLabel(0);
    }

    public void setParity(Integer vertex, Integer parity) {
        super.setVertexLabel(vertex, new MultiLabel<>(parity));
    }

    public Integer getMaximumParity() {
        return super.getMaximumVertexLabel();
    }

    public Integer getEnergy(Integer source, Integer target) {
        return super.getEdgeLabel(source, target).getLabel();
    }

    public void setEnergy(Integer source, Integer target, Integer energy) {
        super.setEdgeLabel(source, target, new MultiLabel<>(energy));
    }

    public Integer getMaximumEnergy() {
        return super.getMaximumEdgeLabel();
    }

    public HashSet<Integer> getVerticesWithPriority(Integer priority) {
        HashSet<Integer> verticesWithPriority = new HashSet<>();
        for (Integer vertex : getVertices()) {
            if (Objects.equals(getParity(vertex), priority)) {
                verticesWithPriority.add(vertex);
            }
        }
        return verticesWithPriority;
    }

    public void reduceParity() {
        HashMap<Integer, MultiLabel<Integer>> prioritiesMultiLabel = this.getVertexLabels();
        HashMap<Integer, Integer> priorities = new HashMap<>();
        for (Integer vertex : prioritiesMultiLabel.keySet()) {
            priorities.put(vertex, prioritiesMultiLabel.get(vertex).getLabel(0));
        }
        ArrayList<Integer> parityValues = getUniqueValues(priorities);
        HashMap<Integer, Integer> optimizedValues = getOptimizedParityValues(parityValues);
        priorities.replaceAll((v, w) -> optimizedValues.get(priorities.get(v)));
    }

}
